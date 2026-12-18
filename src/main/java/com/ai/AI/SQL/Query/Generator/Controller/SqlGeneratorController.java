package com.ai.AI.SQL.Query.Generator.Controller;






import com.ai.AI.SQL.Query.Generator.DTO.SqlRequest;
import com.ai.AI.SQL.Query.Generator.DTO.SqlResponse;
import com.ai.AI.SQL.Query.Generator.Service.SqlGeneratorService;
import com.ai.AI.SQL.Query.Generator.Service.SqlValidationService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sql")
public class SqlGeneratorController {

    private final SqlGeneratorService sqlGeneratorService;
    private final SqlValidationService sqlValidationService;

    public SqlGeneratorController(
            SqlGeneratorService sqlGeneratorService,
            SqlValidationService sqlValidationService) {

        this.sqlGeneratorService = sqlGeneratorService;
        this.sqlValidationService = sqlValidationService;
    }

    @PostMapping("/generate")
    public SqlResponse generateSql(
            @Valid @RequestBody SqlRequest request) {

        SqlResponse aiResponse =
                sqlGeneratorService.generateSql(request);

        String validation =
                sqlValidationService.validateSql(
                        aiResponse.getGeneratedSql()
                );

        return new SqlResponse(
                aiResponse.getGeneratedSql(),
                aiResponse.getExplanation(),
                validation
        );
    }
}


