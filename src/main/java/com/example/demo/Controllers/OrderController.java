package com.example.demo.Controllers;

import com.example.demo.Entities.CoffeeDrink;
import com.example.demo.Entities.Order;
import com.example.demo.Entities.OrderItem;
import com.example.demo.Repositories.CoffeeDrinkRepository;
import com.example.demo.Repositories.OrderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository orderRepository;
    private final CoffeeDrinkRepository drinkRepository;

    public OrderController(OrderRepository orderRepository, CoffeeDrinkRepository drinkRepository) {
        this.orderRepository = orderRepository;
        this.drinkRepository = drinkRepository;
    }

    @GetMapping("/display")
    public List<Order> getDisplayOrders() {
        return orderRepository.findAll().stream()
                .filter(o -> o.getStatus() == Order.Status.PENDING)
                .toList();
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return (List<Order>) orderRepository.findAll();
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Заказ с id " + id + " не найден"));
    }

    @PostMapping
    public Order createOrder(@RequestBody Map<Long, Integer> itemsRequest) {
        Order order = new Order();
        double total = 0;
        List<OrderItem> orderItems = new ArrayList<>();

        for (Map.Entry<Long, Integer> entry : itemsRequest.entrySet()) {
            CoffeeDrink drink = drinkRepository.findById(entry.getKey()).orElseThrow();

            OrderItem item = new OrderItem();
            item.setDrink(drink);
            item.setQuantity(entry.getValue());
            item.setOrder(order);

            orderItems.add(item);
            total += drink.getPrice() * entry.getValue();
        }

        order.setItems(orderItems);
        order.setTotalAmount(total);
        return orderRepository.save(order);
    }

    @PutMapping("/{id}/status/pending")
    public Order setPending(@PathVariable Long id) {
        Order order = orderRepository.findById(id).orElseThrow();
        order.setStatus(Order.Status.PENDING);
        return orderRepository.save(order);
    }

    @PutMapping("/{id}/status/finished")
    public Order setFinished(@PathVariable Long id) {
        Order order = orderRepository.findById(id).orElseThrow();
        order.setStatus(Order.Status.FINISHED);
        return orderRepository.save(order);
    }

    @PutMapping("/{id}/status/cancelled")
    public Order setCancelled(@PathVariable Long id) {
        Order order = orderRepository.findById(id).orElseThrow();
        order.setStatus(Order.Status.CANCELLED);
        return orderRepository.save(order);
    }
}