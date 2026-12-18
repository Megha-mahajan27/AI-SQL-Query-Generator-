package com.ai.AI.SQL.Query.Generator.Service;



import com.ai.AI.SQL.Query.Generator.DTO.SqlRequest;
import com.ai.AI.SQL.Query.Generator.DTO.SqlResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class SqlGeneratorService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestClient restClient = RestClient.create();

    public SqlResponse generateSql(SqlRequest request) {

        String prompt = """
                You are an expert SQL developer.

                Convert the user's English question into SQL.

                Database Schema:
                %s

                User Question:
                %s

                Return your response in exactly this format:

                SQL:
                SELECT ...

                Explanation:
                Explain the SQL in simple English.

                Do not use Markdown code fences.
                Do not add Markdown headings.
                Do not execute the query.
                """.formatted(
                request.getTableSchema(),
                request.getQuestion()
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
                .uri("https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent")
                .header("x-goog-api-key", apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(Map.class);

        List candidates = (List) response.get("candidates");

        Map candidate = (Map) candidates.get(0);
        Map content = (Map) candidate.get("content");
        List parts = (List) content.get("parts");
        Map part = (Map) parts.get(0);

        String aiResult = (String) part.get("text");

        String cleaned = aiResult
                .replaceAll("(?i)```sql", "")
                .replaceAll("```", "")
                .trim();

        String[] result = cleaned.split(
                "(?im)^\\s*#{0,6}\\s*Explanation\\s*:?\\s*$",
                2
        );

        String generatedSql = result[0]
                .replaceFirst("(?im)^\\s*SQL\\s*:?\\s*", "")
                .trim();

        String explanation = "SQL generated successfully.";

        if (result.length > 1) {
            explanation = result[1].trim();
        }

        return new SqlResponse(
                generatedSql,
                explanation,
                ""
        );
    }
}
