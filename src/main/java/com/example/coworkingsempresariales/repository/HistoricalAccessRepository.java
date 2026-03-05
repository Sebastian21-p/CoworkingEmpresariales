package com.example.coworkingsempresariales.repository;

import com.example.coworkingsempresariales.entity.Branch;
import com.example.coworkingsempresariales.entity.HistoricalAccess;
import com.example.coworkingsempresariales.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface HistoricalAccessRepository extends JpaRepository<HistoricalAccess, Long> {

    boolean existsByPersonAndHiacExitTimeIsNull(Person person);

    long countByBranchAndHiacExitTimeIsNull(Branch branch);

    Optional<HistoricalAccess> findByPersonAndHiacExitTimeIsNull(Person person);

    List<HistoricalAccess> findByBranchAndHiacExitTimeIsNull(Branch branch);

    @Query("SELECT COALESCE(SUM(h.hiacStayedTime), 0) FROM HistoricalAccess h " +
           "WHERE h.person = :person AND h.branch = :branch AND h.hiacExitTime IS NOT NULL")
    Long sumStayedTimeByPersonAndBranch(Person person, Branch branch);

    @Query("SELECT h.person.persName, h.person.persDocument, COUNT(h) " +
           "FROM HistoricalAccess h GROUP BY h.person ORDER BY COUNT(h) DESC LIMIT 10")
    List<Object[]> findTop10PersonsByEntries();

    @Query("SELECT h.person.persName, h.person.persDocument, COUNT(h) " +
           "FROM HistoricalAccess h WHERE h.branch = :branch " +
           "GROUP BY h.person ORDER BY COUNT(h) DESC LIMIT 10")
    List<Object[]> findTop10PersonsByEntriesAndBranch(Branch branch);

    @Query("SELECT h.person.persName, h.person.persDocument, h.branch.branchName, h.hiacEntryTime " +
           "FROM HistoricalAccess h WHERE h.person IN " +
           "(SELECT h2.person FROM HistoricalAccess h2 GROUP BY h2.person HAVING COUNT(h2) = 1)")
    List<Object[]> findFirstTimePersons();

    @Query("SELECT COALESCE(SUM(h.hiacAmountpaid), 0) FROM HistoricalAccess h " +
           "WHERE h.hiacExitTime BETWEEN :start AND :end")
    BigDecimal sumIncomeByDateRange(LocalDateTime start, LocalDateTime end);

    @Query("SELECT h.user.userName, h.user.userEmail, COUNT(h) " +
           "FROM HistoricalAccess h WHERE h.hiacEntryTime BETWEEN :start AND :end " +
           "GROUP BY h.user ORDER BY COUNT(h) DESC LIMIT 3")
    List<Object[]> findTop3OperatorsByEntriesInRange(LocalDateTime start, LocalDateTime end);

    @Query("SELECT h.branch.branchName, COALESCE(SUM(h.hiacAmountpaid), 0) " +
           "FROM HistoricalAccess h WHERE h.hiacExitTime BETWEEN :start AND :end " +
           "GROUP BY h.branch ORDER BY SUM(h.hiacAmountpaid) DESC LIMIT 3")
    List<Object[]> findTop3BranchesByIncomeInRange(LocalDateTime start, LocalDateTime end);

}
