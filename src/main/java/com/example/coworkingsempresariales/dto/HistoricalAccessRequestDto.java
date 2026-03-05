package com.example.coworkingsempresariales.dto;

import lombok.Data;

@Data
public class HistoricalAccessRequestDto {

    private Long branchId;
    private String personName;
    private String personDocument;
    private String personEmail;

}
