package com.example.rewards.rewards_point_calculation.service;

import com.example.rewards.rewards_point_calculation.dto.CustomerRewardSummary;
import com.example.rewards.rewards_point_calculation.dto.RewardSummaryResponse;
import com.example.rewards.rewards_point_calculation.model.Customer;
import com.example.rewards.rewards_point_calculation.model.Purchase;
import com.example.rewards.rewards_point_calculation.repo.CustomerRepository;
import com.example.rewards.rewards_point_calculation.repo.PurchaseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class RewardServiceTest {
    private CustomerRepository customerRepo;
    private PurchaseRepository purchaseRepo;
    private RewardService service;

    private Customer alice;

    @BeforeEach
    void setup() {
        customerRepo = mock(CustomerRepository.class);
        purchaseRepo = mock(PurchaseRepository.class);
        service = new RewardService(customerRepo, purchaseRepo);

        alice = new Customer("Alice");
        // simulate ID
        try {
            var idField = Customer.class.getDeclaredField("id");
            idField.setAccessible(true);
            idField.set(alice, 1L);
        } catch (ReflectiveOperationException ignored) {}
    }

    @Test
    void invalidRangeThrows() {
        LocalDate start = LocalDate.of(2024, 3, 31);
        LocalDate end = LocalDate.of(2024, 1, 01);
        assertThatThrownBy(() -> service.computeRewards(start, end))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("End date");
    }

}
