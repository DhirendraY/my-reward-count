package com.example.rewards.rewards_point_calculation.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


public class RewardControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void getRewardsForAllCustomers() throws Exception {
        mockMvc.perform(get("/api/rewards")
                        .param("start", "2024-01-01")
                        .param("end", "2024-03-31"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customers", hasSize(3)))
                .andExpect(jsonPath("$.customers[?(@.customerName=='Alice')].totalPoints", notNullValue()))
                .andExpect(jsonPath("$.customers[?(@.customerName=='Bob')].monthlyPoints", notNullValue()));
    }

    @Test
    void getRewardsForCustomer() throws Exception {
        mockMvc.perform(get("/api/rewards/1")
                        .param("start", "2024-01-01")
                        .param("end", "2024-03-31"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customerName", is("Alice")))
                .andExpect(jsonPath("$.monthlyPoints", not(empty())));
    }

    @Test
    void badDateFormatReturns400() throws Exception {
        mockMvc.perform(get("/api/rewards")
                        .param("start", "01-01-2024") // invalid format
                        .param("end", "2024-03-31"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error", is("Bad Request")));
    }

    @Test
    void endBeforeStartReturns400() throws Exception {
        mockMvc.perform(get("/api/rewards")
                        .param("start", "2024-03-31")
                        .param("end", "2024-01-01"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", containsString("End date")));
    }

    @Test
    void customerNotFoundReturns404() throws Exception {
        mockMvc.perform(get("/api/rewards/999")
                        .param("start", "2024-01-01")
                        .param("end", "2024-03-31"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error", is("Not Found")));
    }
}
