package com.example.rewards.rewards_point_calculation.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PointsCalculator {

    private PointsCalculator(){}

    public static long calculatePoints(BigDecimal amount) {

        if(amount == null){
            throw new IllegalArgumentException("Amount can not be null");
        }
        if(amount.signum() < 0){
            throw new IllegalArgumentException("Amount can not be negative: "+amount);
        }

        long dollar = amount.setScale(0, RoundingMode.FLOOR).longValue();
        if(dollar <=50){
            return 0L;
        }
        //1 point for above 50 dollar
        if(dollar <=100){
            return dollar -50;
        }
        //dollar > 100
        long above100 = dollar -100;
        return (above100*2)+50; // adding 50 points for above 100  dollar
    }

}
