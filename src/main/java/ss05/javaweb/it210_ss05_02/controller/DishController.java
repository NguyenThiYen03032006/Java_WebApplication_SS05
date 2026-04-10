package ss05.javaweb.it210_ss05_02.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ss05.javaweb.it210_ss05_02.model.Dish;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/bai2")
public class DishController {

    @GetMapping("/dishes")
    public String listDishes(Model model) {
        List<Dish> dishes = new ArrayList<>();

        // Dữ liệu giả lập (Mock data)
        dishes.add(new Dish(1L, "Phở Bò Hà Nội", 55000.0, true));
        dishes.add(new Dish(2L, "Bún Chả", 45000.0, false));
        dishes.add(new Dish(3L, "Nem Công Chả Phượng", 150000.0, true));
        dishes.add(new Dish(4L, "Rượu Vang Đà Lạt", 350000.0, false));

        // Trường hợp test bẫy dữ liệu: Nếu muốn test danh sách rỗng, hãy comment các dòng add ở trên
        model.addAttribute("dishes", dishes);

        return "dish-list"; // Trỏ đến WEB-INF/templates/dish-list.html
    }
}