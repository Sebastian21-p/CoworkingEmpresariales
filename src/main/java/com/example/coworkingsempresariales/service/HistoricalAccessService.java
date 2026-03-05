package com.example.coworkingsempresariales.service;

import com.example.coworkingsempresariales.dto.HistoricalAccessRequestDto;
import com.example.coworkingsempresariales.dto.HistoricalAccessResponseDto;

import java.util.List;

public interface HistoricalAccessService {

    HistoricalAccessResponseDto registerEntry(HistoricalAccessRequestDto historicalAccessRequestDto);

    HistoricalAccessResponseDto registerExit(HistoricalAccessRequestDto historicalAccessRequestDto);

    List<HistoricalAccessResponseDto> getActivePersons(Long branchId);

}
