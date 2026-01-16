package com.example.rewards.rewards_point_calculation.util;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PointCalculatorTest {
    @Test
    void zeroPointsForAmountsAtOrBelow50() {
        assertThat(PointsCalculator.calculatePoints(new BigDecimal("0"))).isZero();
        assertThat(PointsCalculator.calculatePoints(new BigDecimal("50"))).isZero();
        assertThat(PointsCalculator.calculatePoints(new BigDecimal("49.99"))).isZero();
    }

    @Test
    void onePointPerDollarBetween50And100() {
        assertThat(PointsCalculator.calculatePoints(new BigDecimal("51"))).isEqualTo(1);
        assertThat(PointsCalculator.calculatePoints(new BigDecimal("75.25"))).isEqualTo(25);
        assertThat(PointsCalculator.calculatePoints(new BigDecimal("100"))).isEqualTo(50);
    }

    @Test
    void twoPointsOver100Plus50Between50And100() {
        assertThat(PointsCalculator.calculatePoints(new BigDecimal("120"))).isEqualTo(90); // 2*20 + 50
        assertThat(PointsCalculator.calculatePoints(new BigDecimal("130"))).isEqualTo(110); // 2*30 + 50
        assertThat(PointsCalculator.calculatePoints(new BigDecimal("200"))).isEqualTo(250); // 2*100 + 50
    }

    @Test
    void negativeAmountThrows() {
        assertThatThrownBy(() -> PointsCalculator.calculatePoints(new BigDecimal("-1")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("negative");
    }

    @Test
    void nullAmountThrows() {
        assertThatThrownBy(() -> PointsCalculator.calculatePoints(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("null");
    }
}
