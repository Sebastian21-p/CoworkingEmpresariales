package com.example.coworkingsempresariales.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class HistoricalAccessResponseDto {

    private String personName;
    private String personDocument;
    private String branchName;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private Long stayedTime;
    private BigDecimal amountPaid;
}
