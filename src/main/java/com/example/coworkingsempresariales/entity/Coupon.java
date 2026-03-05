package com.example.coworkingsempresariales.entity;

import com.example.coworkingsempresariales.entity.enums.CouponState;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "coupon", schema = "coworking")
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long couponId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "pers_id")
    private Person person;

    @ManyToOne
    @JoinColumn(name = "bran_id")
    private Branch branch;

    @Column(name = "coup_generationdate")
    private LocalDateTime coupGenerationDate;

    @Column(name = "coup_expirationdate")
    private LocalDateTime coupExpirationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "coup_state")
    private CouponState coupState;

    @Column(name = "coup_usedate")
    private LocalDateTime coupUseDate;

}
