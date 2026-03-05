package com.example.coworkingsempresariales.controller;

import com.example.coworkingsempresariales.service.IndicatorService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/api/indicators")
public class IndicatorController {

    private final IndicatorService indicatorService;

    @GetMapping("/top10-persons")
    public ResponseEntity<List<Map<String, Object>>> getTop10Persons() {
        return ResponseEntity.ok(indicatorService.getTop10Persons());
    }

    @GetMapping("/top10-persons/branch/{branchId}")
    public ResponseEntity<List<Map<String, Object>>> getTop10PersonsByBranch(@PathVariable Long branchId) {
        return ResponseEntity.ok(indicatorService.getTop10PersonsByBranch(branchId));
    }

    @GetMapping("/first-time")
    public ResponseEntity<List<Map<String, Object>>> getFirstTimePersons() {
        return ResponseEntity.ok(indicatorService.getFirstTimePersons());
    }

    @GetMapping("/income")
    public ResponseEntity<Map<String, BigDecimal>> getEconomicIncome() {
        return ResponseEntity.ok(indicatorService.getEconomicIncome());
    }

    @GetMapping("/top3-operators")
    public ResponseEntity<List<Map<String, Object>>> getTop3Operators() {
        return ResponseEntity.ok(indicatorService.getTop3Operators());
    }

    @GetMapping("/top3-branches")
    public ResponseEntity<List<Map<String, Object>>> getTop3Branches() {
        return ResponseEntity.ok(indicatorService.getTop3Branches());
    }
}
