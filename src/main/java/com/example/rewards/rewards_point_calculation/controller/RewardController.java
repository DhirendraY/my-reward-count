package com.example.rewards.rewards_point_calculation.controller;

import com.example.rewards.rewards_point_calculation.dto.CustomerRewardSummary;
import com.example.rewards.rewards_point_calculation.dto.RewardSummaryResponse;
import com.example.rewards.rewards_point_calculation.service.RewardService;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

/**
 * Entry point for the Rewards API Spring Boot application.
 */

@RestController
@RequestMapping(path = "/api/rewards", produces = MediaType.APPLICATION_JSON_VALUE)
public class RewardController {

    private final RewardService rewardsService;

    public RewardController(RewardService rewardsService) {
        this.rewardsService = rewardsService;
    }

    /**
     * Returns reward summaries for all customers between start and end (inclusive).
     *
     * @param start start date in ISO (yyyy-MM-dd)
     * @param end end date in ISO (yyyy-MM-dd)
     * @return response containing per-customer monthly and total points
     */
    @GetMapping
    public RewardSummaryResponse getRewards(
            @RequestParam @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end){

        return  rewardsService.computeRewards(start, end);

    }

    /**
     * Returns reward summary for a specific customer between start and end (inclusive).
     *
     * @param customerId id of the customer
     * @param start start date in ISO (yyyy-MM-dd)
     * @param end end date in ISO (yyyy-MM-dd)
     * @return customer summary
     */
    @GetMapping("/{customerId}")
    public CustomerRewardSummary getRewardsForCustomer(
            @PathVariable Long customerId,
            @RequestParam @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {

        return rewardsService.computeRewardsForCustomer(customerId, start, end);

    }


}
