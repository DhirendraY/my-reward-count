package com.example.rewards.rewards_point_calculation.repo;

import com.example.rewards.rewards_point_calculation.model.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {

    /**
     * Fetches all purchases occurring (inclusive) between start and end dates.
     *
     * @param start inclusive start date
     * @param end   inclusive end date
     * @return list of matching purchases
     */
    List<Purchase> findByPurchaseDateBetween(LocalDate start, LocalDate end);


    /**
     * Fetches purchases for a given customer within a date range.
     *
     * @param customerId customer id
     * @param start inclusive start date
     * @param end   inclusive end date
     * @return list of matching purchases
     */
    List<Purchase> findByCustomer_IdAndPurchaseDateBetween(Long customerId, LocalDate start, LocalDate end);
}
