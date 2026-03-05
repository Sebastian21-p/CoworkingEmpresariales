package com.example.coworkingsempresariales.service;

import com.example.coworkingsempresariales.dto.CouponResponseDto;

import java.util.List;

public interface CouponService {

    List<CouponResponseDto> getCouponsByPerson(String document);

    CouponResponseDto redeemCoupon(Long couponId);

}
