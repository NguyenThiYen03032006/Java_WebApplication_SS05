package ss05.javaweb.it210_ss05_5.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ss05.javaweb.it210_ss05_5.model.Dish;
import ss05.javaweb.it210_ss05_5.model.OrderDetail;
import ss05.javaweb.it210_ss05_5.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public OrderDetail processOrder(int dishId, int quantity) {
        Dish dish = orderRepository.findDishById(dishId);
        if (dish == null) {
            throw new IllegalArgumentException("Dish not found!");
        }

        double subtotal = dish.getPrice() * quantity;
        double tax = subtotal * 0.1; // 10% tax
        double total = subtotal + tax;

        return new OrderDetail(dish, quantity, subtotal, tax, total);
    }
}