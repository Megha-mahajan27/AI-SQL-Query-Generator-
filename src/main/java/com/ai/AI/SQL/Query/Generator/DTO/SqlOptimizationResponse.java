package com.ai.AI.SQL.Query.Generator.DTO;




public class SqlOptimizationResponse {

    private String optimizedSql;
    private String explanation;
    private String performanceSuggestions;
    private String indexRecommendations;

    public SqlOptimizationResponse(
            String optimizedSql,
            String explanation,
            String performanceSuggestions,
            String indexRecommendations) {

        this.optimizedSql = optimizedSql;
        this.explanation = explanation;
        this.performanceSuggestions = performanceSuggestions;
        this.indexRecommendations = indexRecommendations;
    }

    public String getOptimizedSql() {
        return optimizedSql;
    }

    public String getExplanation() {
        return explanation;
    }

    public String getPerformanceSuggestions() {
        return performanceSuggestions;
    }

    public String getIndexRecommendations() {
        return indexRecommendations;
    }
}
