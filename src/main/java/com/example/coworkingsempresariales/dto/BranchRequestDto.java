package com.example.coworkingsempresariales.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BranchRequestDto {

    private String name;
    private String address;
    private Integer maxCapacity;
    private BigDecimal costHour;

}
