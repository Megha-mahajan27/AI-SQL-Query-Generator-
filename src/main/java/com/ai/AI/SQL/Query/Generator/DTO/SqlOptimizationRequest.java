package com.ai.AI.SQL.Query.Generator.DTO;




import jakarta.validation.constraints.NotBlank;

public class SqlOptimizationRequest {

    @NotBlank(message = "SQL query cannot be empty")
    private String sqlQuery;

    @NotBlank(message = "Table schema cannot be empty")
    private String tableSchema;

    public String getSqlQuery() {
        return sqlQuery;
    }

    public void setSqlQuery(String sqlQuery) {
        this.sqlQuery = sqlQuery;
    }

    public String getTableSchema() {
        return tableSchema;
    }

    public void setTableSchema(String tableSchema) {
        this.tableSchema = tableSchema;
    }
}
