package com.example.coworkingsempresariales.controller;

import com.example.coworkingsempresariales.dto.CouponResponseDto;
import com.example.coworkingsempresariales.service.CouponService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/coupons")
public class CouponController {

    private CouponService couponService;

    @GetMapping("/person/{document}")
    public ResponseEntity<List<CouponResponseDto>> getCoupons(@PathVariable String document) {
        return ResponseEntity.ok(couponService.getCouponsByPerson(document));
    }

    @PutMapping("/{couponId}/redeem")
    public ResponseEntity<CouponResponseDto> redeemCoupon(@PathVariable Long couponId) {
        return ResponseEntity.ok(couponService.redeemCoupon(couponId));
    }

}
