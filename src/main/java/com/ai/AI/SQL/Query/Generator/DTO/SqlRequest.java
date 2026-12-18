package com.ai.AI.SQL.Query.Generator.DTO;





import jakarta.validation.constraints.NotBlank;

public class SqlRequest {

    @NotBlank(message = "Question cannot be empty")
    private String question;

    @NotBlank(message = "Table schema cannot be empty")
    private String tableSchema;

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getTableSchema() {
        return tableSchema;
    }

    public void setTableSchema(String tableSchema) {
        this.tableSchema = tableSchema;
    }
}
