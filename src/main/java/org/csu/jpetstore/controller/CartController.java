package org.csu.jpetstore.controller;

import jakarta.servlet.http.HttpSession;
import org.csu.jpetstore.domain.*;
import org.csu.jpetstore.service.CartService;
import org.csu.jpetstore.service.CatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.*;

@Controller
@RequestMapping("/cart")

@SessionAttributes(names= {"categories","numberOfCategories"})
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private CatalogService catalogService;

    // 查看购物车
    @GetMapping("/view")
    public String viewCat(Model model){

        List<Category> categories = catalogService.getCategoryList();
        model.addAttribute("categories",categories);
        int numberOfCategories = 8;
        model.addAttribute("numberOfCategories",numberOfCategories);
        return "cart/cart";
    }
    @PostMapping("/find/{categoryId}")
    public String getCategory(@PathVariable String categoryId,Model model) {
        System.out.println("qwq");
        Category category = catalogService.getCategory(categoryId);
        model.addAttribute("category", category);
        return "cart/find"; // 返回 Thymeleaf 模板名称
    }

    //修改订单
    @GetMapping("/input")

    public String reviseOrder(){
        return "cart/Input";
    }

    //增加订单
    @PostMapping("/add")
    public String addOrder(){
        return "cart/cart";
    }
}