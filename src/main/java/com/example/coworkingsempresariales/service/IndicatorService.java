package com.example.coworkingsempresariales.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface IndicatorService {

    List<Map<String, Object>> getTop10Persons();
    List<Map<String, Object>> getTop10PersonsByBranch(Long branchId);
    List<Map<String, Object>> getFirstTimePersons();

    Map<String, BigDecimal> getEconomicIncome();

    List<Map<String, Object>> getTop3Operators();
    List<Map<String, Object>> getTop3Branches();
}
