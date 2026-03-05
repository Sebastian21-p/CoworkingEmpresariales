package com.example.coworkingsempresariales.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "historicalaccess", schema = "coworking")
public class HistoricalAccess {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long historicalaccessid;

    @Column(name = "hiac_amountpaid")
    private BigDecimal hiacAmountpaid;

    @Column(name = "hiac_entrytime")
    private LocalDateTime hiacEntryTime;

    @Column(name = "hiac_exittime")
    private LocalDateTime hiacExitTime;

    @Column(name = "hiac_stayedtime")
    private Long hiacStayedTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bran_id")
    private Branch branch;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pers_id")
    private Person person;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

}
