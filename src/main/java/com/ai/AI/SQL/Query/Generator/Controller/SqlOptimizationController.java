package com.ai.AI.SQL.Query.Generator.Controller;



import com.ai.AI.SQL.Query.Generator.DTO.SqlOptimizationRequest;
import com.ai.AI.SQL.Query.Generator.DTO.SqlOptimizationResponse;
import com.ai.AI.SQL.Query.Generator.Service.SqlOptimizationService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sql")
public class SqlOptimizationController {

    private final SqlOptimizationService optimizationService;

    public SqlOptimizationController(
            SqlOptimizationService optimizationService) {

        this.optimizationService = optimizationService;
    }

    @PostMapping("/optimize")
    public SqlOptimizationResponse optimizeSql(
            @Valid @RequestBody SqlOptimizationRequest request) {

        return optimizationService.optimizeSql(request);
    }
}
