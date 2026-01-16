package com.example.rewards.rewards_point_calculation.repo;

import com.example.rewards.rewards_point_calculation.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
