package com.example.coworkingsempresariales.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class CouponResponseDto {

    private Long couponId;
    private String personName;
    private String personDocument;
    private String branchName;
    private String couponState;
    private LocalDateTime generationDate;
    private LocalDateTime expirationDate;
    private LocalDateTime useDate;
}
