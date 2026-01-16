package com.example.rewards.rewards_point_calculation.dto;

import java.time.LocalDate;
import java.util.List;


/**
 * API response aggregating reward summaries across customers for a date window.
 *
 * @param start inclusive start date
 * @param end inclusive end date
 * @param customers list of customer summaries
 */
public record RewardSummaryResponse(LocalDate start,
                                    LocalDate end,
                                    List<CustomerRewardSummary> customer) {
}
