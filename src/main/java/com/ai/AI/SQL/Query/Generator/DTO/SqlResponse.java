package com.ai.AI.SQL.Query.Generator.DTO;






public class SqlResponse {

    private String generatedSql;
    private String explanation;
    private String validationStatus;

    public SqlResponse(
            String generatedSql,
            String explanation,
            String validationStatus) {

        this.generatedSql = generatedSql;
        this.explanation = explanation;
        this.validationStatus = validationStatus;
    }

    public String getGeneratedSql() {
        return generatedSql;
    }

    public String getExplanation() {
        return explanation;
    }

    public String getValidationStatus() {
        return validationStatus;
    }
}



