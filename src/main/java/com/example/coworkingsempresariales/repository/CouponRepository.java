package com.example.coworkingsempresariales.repository;

import com.example.coworkingsempresariales.dto.CouponResponseDto;
import com.example.coworkingsempresariales.entity.Branch;
import com.example.coworkingsempresariales.entity.Coupon;
import com.example.coworkingsempresariales.entity.Person;
import com.example.coworkingsempresariales.entity.enums.CouponState;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CouponRepository extends JpaRepository<Coupon, Long> {

    boolean existsByPersonAndBranchAndCoupState(Person person, Branch branch, CouponState coupState);

    List<Coupon> findByPerson(Person person);

}
