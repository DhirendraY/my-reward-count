package com.example.rewards.rewards_point_calculation.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents a customer enrolled in the rewards program.
 */

@Entity
@Table(name ="customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = true, length = 50)
    private String name;

    public Customer(String name) {
        this.name = name;
    }

    protected Customer(){

    }

    public Long getId() {
        return id;
    }
/*
    public void setId(Long id) {
        this.id = id;
    }*/

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
