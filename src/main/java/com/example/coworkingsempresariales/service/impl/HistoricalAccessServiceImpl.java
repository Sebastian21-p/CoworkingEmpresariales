package com.example.coworkingsempresariales.service.impl;

import com.example.coworkingsempresariales.dto.HistoricalAccessRequestDto;
import com.example.coworkingsempresariales.dto.HistoricalAccessResponseDto;
import com.example.coworkingsempresariales.entity.*;
import com.example.coworkingsempresariales.entity.enums.CouponState;
import com.example.coworkingsempresariales.client.NotificationClient;
import com.example.coworkingsempresariales.exception.BadRequestException;
import com.example.coworkingsempresariales.repository.*;
import com.example.coworkingsempresariales.service.HistoricalAccessService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@Service
public class HistoricalAccessServiceImpl implements HistoricalAccessService {

    private final HistoricalAccessRepository historicalAccessRepository;
    private final BranchRepository branchRepository;
    private final PersonRepository personRepository;
    private final UserRepository userRepository;
    private final CouponRepository couponRepository;
    private final NotificationClient notificationClient;

    @Override
    public HistoricalAccessResponseDto registerEntry(HistoricalAccessRequestDto dto) {

        Branch branch = branchRepository.findById(dto.getBranchId())
                .orElseThrow(() -> new BadRequestException("Sede no encontrada con id: " + dto.getBranchId()));

        Person person = personRepository.findByPersDocument(dto.getPersonDocument())
                .orElseGet(() -> {
                    Person newPerson = new Person();
                    newPerson.setPersName(dto.getPersonName());
                    newPerson.setPersDocument(dto.getPersonDocument());
                    newPerson.setPersEmail(dto.getPersonEmail());
                    return personRepository.save(newPerson);
                });

        if (historicalAccessRepository.existsByPersonAndHiacExitTimeIsNull(person)) {
            throw new BadRequestException("La persona con documento " + dto.getPersonDocument()
                    + " ya tiene un ingreso activo");
        }

        long personasActivas = historicalAccessRepository.countByBranchAndHiacExitTimeIsNull(branch);
        if (personasActivas >= branch.getBranchMaxCapacity()) {
            throw new BadRequestException("La sede " + branch.getBranchName()
                    + " ha alcanzado su capacidad máxima (" + branch.getBranchMaxCapacity() + ")");
        }

        String emailOperador = SecurityContextHolder.getContext().getAuthentication().getName();
        User operador = userRepository.findByUserEmail(emailOperador)
                .orElseThrow(() -> new BadRequestException("Operador no encontrado"));

        HistoricalAccess access = new HistoricalAccess();
        access.setBranch(branch);
        access.setPerson(person);
        access.setUser(operador);
        access.setHiacEntryTime(LocalDateTime.now());

        HistoricalAccess saved = historicalAccessRepository.save(access);

        return toResponseDto(saved);
    }

    @Override
    public HistoricalAccessResponseDto registerExit(HistoricalAccessRequestDto dto) {

        Person person = personRepository.findByPersDocument(dto.getPersonDocument())
                .orElseThrow(() -> new BadRequestException("Person no encontrado"));

        HistoricalAccess access = historicalAccessRepository.findByPersonAndHiacExitTimeIsNull(person)
                .orElseThrow(() -> new BadRequestException("No existe ingreso activo"));

        access.setHiacExitTime(LocalDateTime.now());
        access.setHiacStayedTime(stayedTimeCalculated(access));
        access.setHiacAmountpaid(calculatedAmountPaid(access));

        HistoricalAccess saved = historicalAccessRepository.save(access);

        long total = historicalAccessRepository.sumStayedTimeByPersonAndBranch(saved.getPerson(), saved.getBranch());

        if(total >= 1200 && !couponRepository.existsByPersonAndBranchAndCoupState(saved.getPerson(), saved.getBranch(), CouponState.ACTIVO)) {
            Coupon coupon = new Coupon();
            coupon.setBranch(saved.getBranch());
            coupon.setPerson(saved.getPerson());
            coupon.setCoupState(CouponState.ACTIVO);
            coupon.setCoupGenerationDate(LocalDateTime.now());
            coupon.setCoupExpirationDate(LocalDateTime.now().plusDays(10));
            couponRepository.save(coupon);

            notificationClient.sendCouponNotification(
                    saved.getPerson().getPersName(),
                    saved.getPerson().getPersDocument(),
                    saved.getPerson().getPersEmail(),
                    saved.getBranch().getBranchName()
            );
        }

        return toResponseDto(saved);
    }

    private Long stayedTimeCalculated(HistoricalAccess historicalAccess) {
        LocalDateTime hiacEntryTime = historicalAccess.getHiacEntryTime();
        LocalDateTime hiacExitTime = historicalAccess.getHiacExitTime();

        return Duration.between(hiacEntryTime, hiacExitTime).toMinutes();
    }

    private BigDecimal calculatedAmountPaid(HistoricalAccess historicalAccess) {
        BigDecimal minutos = BigDecimal.valueOf(stayedTimeCalculated(historicalAccess));

        BigDecimal horas = minutos.divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP);

        BigDecimal amount = horas.multiply(
                historicalAccess.getBranch().getBranchCostHour()
        );
        return  amount;

    }

    @Override
    public List<HistoricalAccessResponseDto> getActivePersons(Long branchId) {
        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new BadRequestException("Sede no encontrada con id: " + branchId));

        return historicalAccessRepository.findByBranchAndHiacExitTimeIsNull(branch)
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    private HistoricalAccessResponseDto toResponseDto(HistoricalAccess access) {
        return new HistoricalAccessResponseDto(
                access.getPerson().getPersName(),
                access.getPerson().getPersDocument(),
                access.getBranch().getBranchName(),
                access.getHiacEntryTime(),
                access.getHiacExitTime(),
                access.getHiacStayedTime(),
                access.getHiacAmountpaid()
        );
    }
}
