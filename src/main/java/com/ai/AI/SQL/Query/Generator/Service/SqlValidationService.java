package com.ai.AI.SQL.Query.Generator.Service;



import org.springframework.stereotype.Service;

@Service
public class SqlValidationService {

    public String validateSql(String sql) {

        // Check empty SQL
        if (sql == null || sql.isBlank()) {
            return "INVALID: SQL query is empty.";
        }

        String cleanedSql = sql.trim();
        String upperSql = cleanedSql.toUpperCase();

        // Only SELECT queries allowed
        if (!upperSql.matches("(?s)^SELECT\\b.*")) {
            return "REJECTED: Only SELECT queries are allowed.";
        }

        // Check FROM clause
        if (!upperSql.matches("(?s).*\\bFROM\\b.*")) {
            return "REJECTED: SELECT query must contain a FROM clause.";
        }

        // Check dangerous SQL keywords
        String[] dangerousCommands = {
                "DROP",
                "DELETE",
                "TRUNCATE",
                "UPDATE",
                "INSERT",
                "ALTER",
                "CREATE",
                "EXEC",
                "GRANT",
                "REVOKE"
        };

        for (String command : dangerousCommands) {

            if (upperSql.matches(
                    "(?s).*\\b" + command + "\\b.*")) {

                return "REJECTED: Dangerous SQL command detected.";
            }
        }

        // Check multiple SQL statements
        String sqlWithoutFinalSemicolon =
                cleanedSql.replaceFirst(";\\s*$", "");

        if (sqlWithoutFinalSemicolon.contains(";")) {
            return "REJECTED: Multiple SQL statements are not allowed.";
        }

        // Reject SQL comments
        if (cleanedSql.contains("--")
                || cleanedSql.contains("/*")
                || cleanedSql.contains("*/")
                || cleanedSql.contains("#")) {

            return "REJECTED: SQL comments are not allowed.";
        }

        return "VALID: SQL query is safe for review.";
    }
    public void testValidation() {

        String sql = "SELECT * FROM employees -- comment";

        String result = validateSql(sql);

        System.out.println(result);
    }
}

