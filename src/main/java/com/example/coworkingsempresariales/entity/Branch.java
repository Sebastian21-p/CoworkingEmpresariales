package com.example.coworkingsempresariales.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "branch", schema = "coworking")
public class Branch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long branchId;

    @Column(name = "bran_name", nullable = false)
    private String branchName;

    @Column(name = "bran_address", nullable = false)
    private String branchAddress;

    @Column(name = "bran_maxcapacity", nullable = false)
    private Integer branchMaxCapacity;

    @Column(name = "bran_costhour", nullable = false)
    private BigDecimal branchCostHour;

}
