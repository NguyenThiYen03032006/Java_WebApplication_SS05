package ss05.javaweb.it210_ss05_5.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ss05.javaweb.it210_ss05_5.model.OrderDetail;
import ss05.javaweb.it210_ss05_5.service.OrderService;

@Controller
@RequestMapping("/")
public class DishDetailController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/order")
    public String showOrderForm(Model model) {
        return "/order-form";
    }

    @PostMapping("/order")
    public String processOrder(@RequestParam("dishId") int dishId,
                               @RequestParam("quantity") int quantity,
                               Model model) {
        try {
            OrderDetail orderDetail = orderService.processOrder(dishId, quantity);
            model.addAttribute("order", orderDetail);
            return "/order-result";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "/order-error";
        }
    }
}