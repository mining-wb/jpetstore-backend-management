package org.csu.jpetstore.controller;

import jakarta.servlet.http.HttpSession;
import org.csu.jpetstore.domain.Account;
import org.csu.jpetstore.domain.Order;
import org.csu.jpetstore.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/api/param")
    public Order getOrder(@RequestParam int orderId){
        return orderService.getOrder(orderId);
    }

    @GetMapping("/api/param")
    public List<Order> getOrdersByUserID(@RequestParam String userID){
        return orderService.getOrdersByUserID(userID);
    }
    @PostMapping
    @Transactional
    public void updateOrderById(@PathVariable int ordersID,
                                @RequestParam String username){
        orderService.updateOrderById(ordersID,username);
    }

}