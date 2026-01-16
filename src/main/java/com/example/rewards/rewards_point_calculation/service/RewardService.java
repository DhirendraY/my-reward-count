package com.example.rewards.rewards_point_calculation.service;

import com.example.rewards.rewards_point_calculation.dto.CustomerRewardSummary;
import com.example.rewards.rewards_point_calculation.dto.MonthlyPoints;
import com.example.rewards.rewards_point_calculation.dto.RewardSummaryResponse;
import com.example.rewards.rewards_point_calculation.model.Customer;
import com.example.rewards.rewards_point_calculation.model.Purchase;
import com.example.rewards.rewards_point_calculation.repo.CustomerRepository;
import com.example.rewards.rewards_point_calculation.repo.PurchaseRepository;
import com.example.rewards.rewards_point_calculation.util.PointsCalculator;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Business logic to compute rewards across customers and months.
 */

@Service
public class RewardService {

    private final CustomerRepository customerRepository;
    private final PurchaseRepository purchaseRepository;

    public RewardService(CustomerRepository customerRepository, PurchaseRepository purchaseRepository) {
        this.customerRepository = customerRepository;
        this.purchaseRepository = purchaseRepository;
    }

    public RewardSummaryResponse computeRewards(LocalDate start, LocalDate end){
        validateRange(start, end);

        List<Purchase> purchases = purchaseRepository.findByPurchaseDateBetween(start, end);

        Map<Long, List<Purchase>> byCustomer = purchases.stream().collect(
                Collectors.groupingBy(p -> p.getCustomer().getId()));

        List<Customer> allCustomers = customerRepository.findAll();
        Map<Long, Customer> customerById = allCustomers.stream().collect(Collectors.toMap(Customer::getId, c -> c));

        List<CustomerRewardSummary> summaries = new ArrayList<>();

        for ( Customer customer : allCustomers){
            List<Purchase> custPurchase = byCustomer.getOrDefault(customer.getId(), List.of());

            //Group points per YearMonth
            Map<YearMonth, Long> monthPoints = new HashMap<>();
            for (Purchase p : custPurchase){
                YearMonth ym = YearMonth.from(p.getPurchaseDate());
                long points = PointsCalculator.calculatePoints(p.getPrice());
                monthPoints.merge(ym, points, Long::sum);
            }

            //Produces ordered list by Month
            List<MonthlyPoints> monthly = monthPoints.entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .map(e -> new MonthlyPoints(e.getKey(), e.getValue())).toList();

            long total = monthly.stream().mapToLong(MonthlyPoints::points).sum();
            summaries.add(new CustomerRewardSummary(customer.getId(), customer.getName(), monthly, total));
        }
        return new RewardSummaryResponse(start, end, summaries);
    }

    public CustomerRewardSummary computeRewardsForCustomer (Long customerId, LocalDate start, LocalDate end){
       validateRange (start, end);

        List<Purchase> purchases = purchaseRepository.findByCustomer_IdAndPurchaseDateBetween(customerId, start,end);

            Map<YearMonth, Long> monthPoints = new HashMap<> ();

        for (Purchase p: purchases) {
        YearMonth ym = YearMonth.from(p. getPurchaseDate()) ;
        long points = PointsCalculator.calculatePoints(p.getPrice());

        monthPoints.merge( ym, points, Long::sum);

    }

    List<MonthlyPoints> monthly = monthPoints.entrySet().stream()
            .sorted (Map. Entry.comparingByKey())
            .map(e -> new MonthlyPoints(e.getKey(), e. getValue()))
            . toList();

    Long total = monthly.stream ().mapToLong(MonthlyPoints:: points).sum();

     return new CustomerRewardSummary(customerRepository. findById(customerId)
        .orElseThrow( ()-> new NoSuchElementException("Customer not found: " + customerId)).getId(), customerRepository. findById(customerId)
                .orElseThrow( ()-> new NoSuchElementException("Customer not found: " + customerId)).getName(), monthly, total);

    }



    //Method to check end date after start date
    public void validateRange(LocalDate start, LocalDate end){
        Objects.requireNonNull(start, "Start date is required");
        Objects.requireNonNull(end, "end Date is required");
        if(end.isBefore(start)){
            throw new IllegalArgumentException("End date must be after Start date");

        }
    }
}
