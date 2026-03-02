package com.example.demo.Repositories;

import com.example.demo.Entities.CoffeeDrink;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CoffeeDrinkRepository extends CrudRepository<CoffeeDrink, Long> {

}