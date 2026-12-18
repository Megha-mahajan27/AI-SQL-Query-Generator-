package com.ai.AI.SQL.Query.Generator.Service;


import com.ai.AI.SQL.Query.Generator.DTO.SqlOptimizationRequest;
import com.ai.AI.SQL.Query.Generator.DTO.SqlOptimizationResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class SqlOptimizationService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestClient restClient = RestClient.create();

    private static final String GEMINI_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent";

    public SqlOptimizationResponse optimizeSql(
            SqlOptimizationRequest request) {

        String prompt = """
                You are an expert SQL performance engineer.

                Analyze the SQL query and optimize it.

                TABLE SCHEMA:
                %s

                ORIGINAL SQL:
                %s

                Return exactly these four sections:

                Optimized SQL:
                Write the optimized SQL query.

                Explanation:
                Explain what you changed.

                Performance Suggestions:
                Give practical performance suggestions.

                Index Recommendations:
                Suggest useful database indexes.

                Do not execute the query.
                Do not invent tables or columns.
                If no safe optimization is apparent, preserve the original query.
                """.formatted(
                request.getTableSchema(),
                request.getSqlQuery()
        );

        Map<String, Object> body = Map.of(
                "contents", List.of(
                        Map.of(
                                "parts", List.of(
                                        Map.of("text", prompt)
                                )
                        )
                )
        );

        Map response = restClient.post()
                .uri(GEMINI_URL)
                .header("x-goog-api-key", apiKey)
                .header(
                        HttpHeaders.CONTENT_TYPE,
                        MediaType.APPLICATION_JSON_VALUE
                )
                .body(body)
                .retrieve()
                .body(Map.class);

        List candidates = (List) response.get("candidates");
        Map candidate = (Map) candidates.get(0);
        Map content = (Map) candidate.get("content");
        List parts = (List) content.get("parts");
        Map part = (Map) parts.get(0);

        String result = (String) part.get("text");

        result = result.replace("```sql", "")
                       .replace("```SQL", "")
                       .replace("```", "")
                       .trim();

        String optimizedSql = extractSection(
                result, "Optimized SQL:", "Explanation:"
        );

        String explanation = extractSection(
                result, "Explanation:", "Performance Suggestions:"
        );

        String suggestions = extractSection(
                result, "Performance Suggestions:",
                "Index Recommendations:"
        );

        String indexes = extractSection(
                result, "Index Recommendations:", null
        );

        return new SqlOptimizationResponse(
                optimizedSql,
                explanation,
                suggestions,
                indexes
        );
    }

    private String extractSection(
            String text,
            String start,
            String end) {

        int startIndex = text.indexOf(start);

        if (startIndex == -1) {
            return "Not provided by AI";
        }

        startIndex += start.length();

        int endIndex = end == null
                ? text.length()
                : text.indexOf(end, startIndex);

        if (endIndex == -1) {
            endIndex = text.length();
        }

        return text.substring(startIndex, endIndex).trim();
    }
}
