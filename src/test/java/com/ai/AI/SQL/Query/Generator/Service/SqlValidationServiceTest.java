package com.ai.AI.SQL.Query.Generator.Service;



import org.junit.jupiter.api.Test;
import com.ai.AI.SQL.Query.Generator.Service.SqlValidationService;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
class SqlValidationServiceTest {

    private final SqlValidationService service =
            new SqlValidationService();

    @Test
    void shouldAcceptSelectQuery() {

        String result = service.validateSql(
                "SELECT * FROM employees"
        );

        assertEquals(
                "VALID: SQL query is safe for review.",
                result
        );
    }

    @Test
    void shouldRejectDeleteQuery() {

        String result = service.validateSql(
                "DELETE FROM employees"
        );

        assertEquals(
                "REJECTED: Only SELECT queries are allowed.",
                result
        );
    }

    @Test
    void shouldRejectEmptyQuery() {

        String result = service.validateSql("");

        assertEquals(
                "INVALID: SQL query is empty.",
                result
        );
    }

    @Test
    void shouldRejectMultipleStatements() {

        String result = service.validateSql(
                "SELECT * FROM employees; SELECT * FROM departments"
        );

        assertEquals(
                "REJECTED: Multiple SQL statements are not allowed.",
                result
        );
    }

    @Test
    void shouldRejectSqlComments() {

        String result = service.validateSql(
                "SELECT * FROM employees -- comment"
        );

        assertEquals(
                "REJECTED: SQL comments are not allowed.",
                result
        );
    }
}

