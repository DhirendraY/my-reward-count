package com.example.rewards.rewards_point_calculation.dto;

import java.util.List;


/**
 * Summary of rewards for a single customer across months.
 *
 * @param customerId id of customer
 * @param customerName display name of customer
 * @param monthlyPoints ordered list of points per month
 * @param totalPoints cumulative total points across months
 */
public record CustomerRewardSummary(Long customerId,
                                    String customerName,
                                    List<MonthlyPoints> monthlyPointsList,
                                    Long  totalPoints) {
}
