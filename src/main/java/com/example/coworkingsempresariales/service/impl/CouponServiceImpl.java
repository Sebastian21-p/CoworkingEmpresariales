package com.example.coworkingsempresariales.service.impl;

import com.example.coworkingsempresariales.dto.CouponResponseDto;
import com.example.coworkingsempresariales.entity.Coupon;
import com.example.coworkingsempresariales.entity.Person;
import com.example.coworkingsempresariales.entity.enums.CouponState;
import com.example.coworkingsempresariales.exception.BadRequestException;
import com.example.coworkingsempresariales.repository.CouponRepository;
import com.example.coworkingsempresariales.repository.PersonRepository;
import com.example.coworkingsempresariales.service.CouponService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@Service
public class CouponServiceImpl implements CouponService {

    private CouponRepository couponRepository;
    private PersonRepository personRepository;

    @Override
    public List<CouponResponseDto> getCouponsByPerson(String document) {

        Person person = personRepository.findByPersDocument(document)
                .orElseThrow(() -> new BadRequestException("Persona no encontrada con documento: " + document));

        return couponRepository.findByPerson(person)
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public CouponResponseDto redeemCoupon(Long couponId) {

        Coupon coupon = couponRepository.findById(couponId)
                .orElseThrow(() -> new BadRequestException("Cupón no encontrado con id: " + couponId));

        if (coupon.getCoupState() != CouponState.ACTIVO) {
            throw new BadRequestException("El cupón no está activo. Estado actual: " + coupon.getCoupState());
        }

        if (coupon.getCoupExpirationDate().isBefore(LocalDateTime.now())) {
            coupon.setCoupState(CouponState.EXPIRADO);
            couponRepository.save(coupon);
            throw new BadRequestException("El cupón ha expirado");
        }

        coupon.setCoupState(CouponState.UTILIZADO);
        coupon.setCoupUseDate(LocalDateTime.now());
        Coupon saved = couponRepository.save(coupon);

        return toResponseDto(saved);
    }

    private CouponResponseDto toResponseDto(Coupon coupon) {
        return new CouponResponseDto(
                coupon.getCouponId(),
                coupon.getPerson().getPersName(),
                coupon.getPerson().getPersDocument(),
                coupon.getBranch().getBranchName(),
                coupon.getCoupState().name(),
                coupon.getCoupGenerationDate(),
                coupon.getCoupExpirationDate(),
                coupon.getCoupUseDate()
        );
    }
}
