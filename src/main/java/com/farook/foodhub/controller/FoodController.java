package com.farook.foodhub.controller;

import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.PathVariable;

import com.farook.foodhub.entity.Cart;
import com.farook.foodhub.service.CartService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.farook.foodhub.entity.Food;
import com.farook.foodhub.service.FoodService;

@Controller
public class FoodController {

    @Autowired
    private FoodService foodService;
    
    @Autowired
    private CartService cartService;

    @GetMapping("/menu")
    public String menuPage(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            Model model) {

        List<Food> foods;

        if (keyword != null && !keyword.isEmpty()) {

            foods = foodService.searchFoods(keyword);

        }
        else if (category != null && !category.isEmpty()) {

            foods = foodService.getFoodsByCategory(category);

        }
        else {

            foods = foodService.getAllFoods();

        }

        model.addAttribute("foods", foods);

        return "menu";
    }
    
    @GetMapping("/add-to-cart/{id}")
    public String addToCart(@PathVariable Long id) {

        Food food = foodService.getFoodById(id);

        if (food != null) {

            Cart cart = new Cart();

            cart.setFoodName(food.getFoodName());
            cart.setPrice(food.getPrice());
            cart.setQuantity(1);

            cartService.saveCart(cart);
        }

        return "redirect:/cart";
    }
}                                     