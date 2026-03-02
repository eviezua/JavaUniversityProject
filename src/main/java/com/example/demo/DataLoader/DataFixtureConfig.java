package com.example.demo.DataLoader;

import com.example.demo.Entities.CoffeeDrink;
import com.example.demo.Repositories.CoffeeDrinkRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataFixtureConfig {

    @Bean
    CommandLineRunner initDatabase(CoffeeDrinkRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                List<CoffeeDrink> menu = List.of(
                        new CoffeeDrink(null, "Espresso", 45.0),
                        new CoffeeDrink(null, "Double Espresso", 65.0),
                        new CoffeeDrink(null, "Americano", 50.0),
                        new CoffeeDrink(null, "Cappuccino", 70.0),
                        new CoffeeDrink(null, "Flat White", 85.0),
                        new CoffeeDrink(null, "Latte Macchiato", 80.0),
                        new CoffeeDrink(null, "Caffe Latte", 75.0),
                        new CoffeeDrink(null, "Raf Coffee", 95.0),
                        new CoffeeDrink(null, "Bumble Coffee", 110.0),
                        new CoffeeDrink(null, "Mochaccino", 85.0),
                        new CoffeeDrink(null, "Irish Cappuccino", 120.0),
                        new CoffeeDrink(null, "Vienna Coffee", 90.0),
                        new CoffeeDrink(null, "Hot Chocolate", 70.0),
                        new CoffeeDrink(null, "White Hot Chocolate", 75.0),
                        new CoffeeDrink(null, "Cocoa", 60.0),
                        new CoffeeDrink(null, "Cortado", 65.0),
                        new CoffeeDrink(null, "Macchiato", 55.0),
                        new CoffeeDrink(null, "Affogato", 100.0),
                        new CoffeeDrink(null, "Iced Americano", 60.0),
                        new CoffeeDrink(null, "Iced Latte", 80.0)
                );

                repository.saveAll(menu);
                System.out.println(">> Data Fixture: 20 drinks loaded into the menu.");
            }
        };
    }
}