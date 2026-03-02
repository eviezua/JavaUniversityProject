package com.example.demo.Controllers;

import com.example.demo.Entities.CoffeeDrink;
import com.example.demo.Repositories.CoffeeDrinkRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drinks")
public class CoffeeDrinkController {

    private final CoffeeDrinkRepository drinkRepository;

    public CoffeeDrinkController(CoffeeDrinkRepository drinkRepository) {
        this.drinkRepository = drinkRepository;
    }

    @GetMapping
    public List<CoffeeDrink> getAll() {
        return (List<CoffeeDrink>) drinkRepository.findAll();
    }

    @GetMapping("/{id}")
    public CoffeeDrink getDrinkById(@PathVariable Long id) {
        return drinkRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Напиток с id " + id + " не найден"));
    }

    @PostMapping
    public CoffeeDrink create(@RequestBody CoffeeDrink drink) {
        return drinkRepository.save(drink);
    }

    @PatchMapping("/{id}/price")
    public CoffeeDrink updatePrice(@PathVariable Long id, @RequestBody Double newPrice) {
        CoffeeDrink drink = drinkRepository.findById(id).orElseThrow();
        drink.setPrice(newPrice);
        return drinkRepository.save(drink);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        drinkRepository.deleteById(id);
    }
}