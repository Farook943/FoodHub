package com.farook.foodhub.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.farook.foodhub.entity.Order;
import com.farook.foodhub.service.OrderService;

@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/orders")
    public String ordersPage(Model model) {

        List<Order> orders = orderService.getAllOrders();

        model.addAttribute("orders", orders);

        return "orders";
    }
}