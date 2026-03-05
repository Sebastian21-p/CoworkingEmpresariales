package com.example.coworkingsempresariales.service.impl;

import com.example.coworkingsempresariales.entity.Branch;
import com.example.coworkingsempresariales.exception.BadRequestException;
import com.example.coworkingsempresariales.repository.BranchRepository;
import com.example.coworkingsempresariales.repository.HistoricalAccessRepository;
import com.example.coworkingsempresariales.service.IndicatorService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
@Service
public class IndicatorServiceImpl implements IndicatorService {

    private final HistoricalAccessRepository historicalAccessRepository;
    private final BranchRepository branchRepository;

    @Override
    public List<Map<String, Object>> getTop10Persons() {
        return historicalAccessRepository.findTop10PersonsByEntries()
                .stream()
                .map(row -> {
                    Map<String, Object> map = new LinkedHashMap<>();
                    map.put("personName", row[0]);
                    map.put("personDocument", row[1]);
                    map.put("totalEntries", row[2]);
                    return map;
                })
                .toList();
    }

    @Override
    public List<Map<String, Object>> getTop10PersonsByBranch(Long branchId) {
        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new BadRequestException("Sede no encontrada con id: " + branchId));

        return historicalAccessRepository.findTop10PersonsByEntriesAndBranch(branch)
                .stream()
                .map(row -> {
                    Map<String, Object> map = new LinkedHashMap<>();
                    map.put("personName", row[0]);
                    map.put("personDocument", row[1]);
                    map.put("totalEntries", row[2]);
                    return map;
                })
                .toList();
    }

    @Override
    public List<Map<String, Object>> getFirstTimePersons() {
        return historicalAccessRepository.findFirstTimePersons()
                .stream()
                .map(row -> {
                    Map<String, Object> map = new LinkedHashMap<>();
                    map.put("personName", row[0]);
                    map.put("personDocument", row[1]);
                    map.put("branchName", row[2]);
                    map.put("entryTime", row[3]);
                    return map;
                })
                .toList();
    }

    @Override
    public Map<String, BigDecimal> getEconomicIncome() {
        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);
        LocalDateTime startOfWeek = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).atStartOfDay();
        LocalDateTime startOfMonth = today.withDayOfMonth(1).atStartOfDay();
        LocalDateTime startOfYear = today.withDayOfYear(1).atStartOfDay();

        Map<String, BigDecimal> income = new LinkedHashMap<>();
        income.put("today", historicalAccessRepository.sumIncomeByDateRange(startOfDay, endOfDay));
        income.put("week", historicalAccessRepository.sumIncomeByDateRange(startOfWeek, endOfDay));
        income.put("month", historicalAccessRepository.sumIncomeByDateRange(startOfMonth, endOfDay));
        income.put("year", historicalAccessRepository.sumIncomeByDateRange(startOfYear, endOfDay));

        return income;
    }

    @Override
    public List<Map<String, Object>> getTop3Operators() {
        LocalDate today = LocalDate.now();
        LocalDateTime startOfWeek = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

        return historicalAccessRepository.findTop3OperatorsByEntriesInRange(startOfWeek, endOfDay)
                .stream()
                .map(row -> {
                    Map<String, Object> map = new LinkedHashMap<>();
                    map.put("operatorName", row[0]);
                    map.put("operatorEmail", row[1]);
                    map.put("totalEntries", row[2]);
                    return map;
                })
                .toList();
    }

    @Override
    public List<Map<String, Object>> getTop3Branches() {
        LocalDate today = LocalDate.now();
        LocalDateTime startOfWeek = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

        return historicalAccessRepository.findTop3BranchesByIncomeInRange(startOfWeek, endOfDay)
                .stream()
                .map(row -> {
                    Map<String, Object> map = new LinkedHashMap<>();
                    map.put("branchName", row[0]);
                    map.put("totalIncome", row[1]);
                    return map;
                })
                .toList();
    }
}
