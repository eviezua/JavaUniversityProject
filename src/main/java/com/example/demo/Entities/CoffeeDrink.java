package com.example.demo.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "coffee_drinks")
public class CoffeeDrink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double price;

    public CoffeeDrink() {}

    public CoffeeDrink(Long id, String name, Double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

}