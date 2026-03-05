package com.example.coworkingsempresariales.controller;

import com.example.coworkingsempresariales.dto.HistoricalAccessRequestDto;
import com.example.coworkingsempresariales.dto.HistoricalAccessResponseDto;
import com.example.coworkingsempresariales.service.HistoricalAccessService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/access")
public class HistoricalAccessController {

    private final HistoricalAccessService historicalAccessService;

    @PostMapping("/entry")
    public ResponseEntity<HistoricalAccessResponseDto> registerEntry(@RequestBody HistoricalAccessRequestDto dto) {
        HistoricalAccessResponseDto response = historicalAccessService.registerEntry(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/exit")
    public ResponseEntity<HistoricalAccessResponseDto> registerExit(@RequestBody HistoricalAccessRequestDto dto) {
        HistoricalAccessResponseDto response = historicalAccessService.registerExit(dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/active/{branchId}")
    public ResponseEntity<List<HistoricalAccessResponseDto>> getActivePersons(@PathVariable Long branchId) {
        return ResponseEntity.ok(historicalAccessService.getActivePersons(branchId));
    }
}
