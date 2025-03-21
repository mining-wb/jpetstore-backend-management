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

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/order")
@SessionAttributes(names = {"orders","numberOfOrders","orderToShow"})
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/api/param/getOrder")
    public Order getOrder(@RequestParam int orderId){
        return orderService.getOrder(orderId);
    }

    @GetMapping("/api/param/getOrders")
    public List<Order> getOrdersByUserID(@RequestParam String userID){
        return orderService.getOrdersByUserID(userID);
    }
    @PostMapping
    @Transactional
    public void updateOrderById(@PathVariable int ordersID,
                                @RequestParam String username){
        orderService.updateOrderById(ordersID,username);
    }

    @GetMapping("/view")
    public String viewOrder(Model model){
        //实际上应从数据库获取orders
        Order order1 = new Order();
        Order order2 = new Order();
        Order order3 = new Order();
        Order order4 = new Order();
        Order order5 = new Order();
        Order order6 = new Order();
        Order order7 = new Order();
        Order order8 = new Order();
        List<Order> orders = new ArrayList<>(Arrays.asList(order1, order2, order3,order4,order5,order6,order7,order8));
        for(int i = 0;i<8;i++){
            orders.get(i).setOrderId(i+1);
            orders.get(i).setUsername("wang"+i+1);
            Date d = new Date();
            orders.get(i).setOrderDate(d);
            BigDecimal b = new BigDecimal((i+1)*100);
            orders.get(i).setTotalPrice(b);
            orders.get(i).setFinished(false);
        }
        model.addAttribute("orders",orders);

        //实际应该通过getLatestOrderId获取
        int numberOfOrders = 8;

        model.addAttribute("numberOfOrders",numberOfOrders);
        return "order/order";
    }

    //搜索订单
    @GetMapping("/toFind")
    public  String searchOrder(){
        return "order/toFindOrder";
    }

    //查询订单
    @PostMapping("/find")
    public String findOrder(@RequestParam String keyword,Model model){
        if(Character.isDigit(keyword.charAt(0))){
            //查orderId,返回order
        }else{
            //查username
        }

        //实际从数据库获取order
        int orderId = 1;
        Order orderToShow = new Order();
        orderToShow.setOrderId(orderId);
        orderToShow.setCardType("Visa");
        orderToShow.setCreditCard("1234567890123456");
        orderToShow.setExprDate("25.3.18");
        orderToShow.setBillFirstName("John");
        orderToShow.setBillLastName("Doe");
        orderToShow.setBillAddr1("123 Main St");
        orderToShow.setBillAddr2("Apt 456");
        orderToShow.setBillCity("Anytown");
        orderToShow.setBillState("CA");
        orderToShow.setBillZip("12345");
        orderToShow.setBillCountry("USA");

        //没有orderToShow则添加进会话,有则修改orderToShow
        if (!model.containsAttribute("orderToShow")) {
            model.addAttribute("orderToShow",orderToShow);
        }else{
            Order o = (Order) model.getAttribute("orderToShow");
            o = orderToShow;
        }

        //前端展示orderToShow详细信息
        return "order/showOrder";
    }

    //修改订单前
    @GetMapping("/toRevise")
    public  String toReviseOrder(@RequestParam int orderId,Model model){
        //实际上从数据库，根据orderId查找修改前order相关数据
        Order orderToShow = new Order();
        orderToShow.setOrderId(orderId);
        orderToShow.setCardType("Visa");
        orderToShow.setCreditCard("1234567890123456");
        orderToShow.setExprDate("25.3.18");
        orderToShow.setBillFirstName("John");
        orderToShow.setBillLastName("Doe");
        orderToShow.setBillAddr1("123 Main St");
        orderToShow.setBillAddr2("Apt 456");
        orderToShow.setBillCity("Anytown");
        orderToShow.setBillState("CA");
        orderToShow.setBillZip("12345");
        orderToShow.setBillCountry("USA");

        //没有orderToShow则添加进会话,有则修改orderToShow
        if (!model.containsAttribute("orderToShow")) {
            model.addAttribute("orderToShow",orderToShow);
        }else{
            Order o = (Order) model.getAttribute("orderToShow");
            o = orderToShow;
        }

        //将修改前数据显示在前端
        return "order/toReviseOrder";
    }

    //提交订单修改
    @PostMapping("/revise")
    public String reviseOrder(@RequestParam int orderId,
                              @RequestParam String cardType,
                              @RequestParam String cardNumber,
                              @RequestParam String expiryDate,
                              @RequestParam String billFirstName,
                              @RequestParam String billLastName,
                              @RequestParam String billAddr1,
                              @RequestParam String billAddr2,
                              @RequestParam String billCity,
                              @RequestParam String billState,
                              @RequestParam String billZip,
                              @RequestParam String billCountry,
                              Model model){
        //根据orderId查找待修改order




        //完成修改后,传到会话的orderToShow
        ArrayList<Order> orders = (ArrayList<Order>) model.getAttribute("orders");
        if(orders == null){
            Order order1 = new Order();
            Order order2 = new Order();
            Order order3 = new Order();
            Order order4 = new Order();
            Order order5 = new Order();
            Order order6 = new Order();
            Order order7 = new Order();
            Order order8 = new Order();
            orders = new ArrayList<>(Arrays.asList(order1, order2, order3,order4,order5,order6,order7,order8));
            for(int i = 0;i<8;i++){
                orders.get(i).setOrderId(i+1);
                orders.get(i).setUsername("wang"+i+1);
                Date d = new Date();
                orders.get(i).setOrderDate(d);
                BigDecimal b = new BigDecimal((i+1)*100);
                orders.get(i).setTotalPrice(b);
                orders.get(i).setFinished(false);
            }
        }
        for(int i = 0;i < 8;i++){
            if(orders.get(i).getOrderId() == orderId){
                orders.get(i).setOrderId(orderId);
                orders.get(i).setOrderId(orderId);
                orders.get(i).setCardType(cardType);
                orders.get(i).setCreditCard(cardNumber);
                orders.get(i).setExprDate(expiryDate);
                orders.get(i).setBillFirstName(billFirstName);
                orders.get(i).setBillLastName(billLastName);
                orders.get(i).setBillAddr1(billAddr1);
                orders.get(i).setBillAddr2(billAddr2);
                orders.get(i).setBillCity(billCity);
                orders.get(i).setBillState(billState);
                orders.get(i).setBillZip(billZip);
                orders.get(i).setBillCountry(billCountry);
            }
        }

        //修改完成跳回主页
        return "order/order";
    }

    //增加订单前
    @GetMapping("/toAdd")
    public  String toAddOrder(){
        return "order/toAddOrder";
    }

    //增加订单
    @PostMapping("/add")
    public String addOrder(@RequestParam String username,
                           @RequestParam BigDecimal totalPrice,
                           @RequestParam boolean isFinished,
                           @RequestParam String cardType,
                           @RequestParam String cardNumber,
                           @RequestParam String expiryDate,
                           @RequestParam String billFirstName,
                           @RequestParam String billLastName,
                           @RequestParam String billAddr1,
                           @RequestParam String billAddr2,
                           @RequestParam String billCity,
                           @RequestParam String billState,
                           @RequestParam String billZip,
                           @RequestParam String billCountry,
                           Model model){
        //数据库插入



        // 修改会话的orders
        ArrayList<Order> orders = (ArrayList<Order>) model.getAttribute("orders");
        if(orders == null){
            Order order1 = new Order();
            Order order2 = new Order();
            Order order3 = new Order();
            Order order4 = new Order();
            Order order5 = new Order();
            Order order6 = new Order();
            Order order7 = new Order();
            Order order8 = new Order();
            orders = new ArrayList<>(Arrays.asList(order1, order2, order3,order4,order5,order6,order7,order8));
            for(int i = 0;i<8;i++){
                orders.get(i).setOrderId(i+1);
                orders.get(i).setUsername("wang"+i+1);
                Date d = new Date();
                orders.get(i).setOrderDate(d);
                BigDecimal b = new BigDecimal((i+1)*100);
                orders.get(i).setTotalPrice(b);
                orders.get(i).setFinished(false);
            }
        }
        Order order = new Order();
        order.setOrderId(9);
        order.setUsername(username);
        Date d = new Date();
        order.setOrderDate(d);
        order.setTotalPrice(totalPrice);
        order.setFinished(isFinished);
        order.setCardType(cardType);
        order.setCreditCard(cardNumber);
        order.setExprDate(expiryDate);
        order.setBillFirstName(billFirstName);
        order.setBillLastName(billLastName);
        order.setBillAddr1(billAddr1);
        order.setBillAddr2(billAddr2);
        order.setBillCity(billCity);
        order.setBillState(billState);
        order.setBillZip(billZip);
        order.setBillCountry(billCountry);
        orders.add(order);

        //返回主界面
        return "order/order";
    }

}