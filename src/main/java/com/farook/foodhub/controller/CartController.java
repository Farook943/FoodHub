package com.farook.foodhub.controller;

import com.farook.foodhub.entity.Order;
import com.farook.foodhub.service.OrderService;

import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.farook.foodhub.entity.Cart;
import com.farook.foodhub.service.CartService;

@Controller
public class CartController {

    @Autowired
    private CartService cartService;
    
    @Autowired
    private OrderService orderService;

    @GetMapping("/cart")
    public String cartPage(Model model) {

        List<Cart> cartItems = cartService.getAllCartItems();

        model.addAttribute("cartItems", cartItems);

        model.addAttribute("totalPrice",
                cartService.getTotalPrice());

        return "cart";
    }
    
    @GetMapping("/remove-cart-item/{id}")
    public String removeCartItem(@PathVariable Long id) {

        cartService.deleteCartItem(id);

        return "redirect:/cart";
    }
    
    @GetMapping("/increase-quantity/{id}")
    public String increaseQuantity(@PathVariable Long id) {

        Cart cart = cartService.getCartItemById(id);

        if (cart != null) {

            cart.setQuantity(cart.getQuantity() + 1);

            cartService.updateCartItem(cart);
        }

        return "redirect:/cart";
    }
    
    @GetMapping("/decrease-quantity/{id}")
    public String decreaseQuantity(@PathVariable Long id) {

        Cart cart = cartService.getCartItemById(id);

        if (cart != null && cart.getQuantity() > 1) {

            cart.setQuantity(cart.getQuantity() - 1);

            cartService.updateCartItem(cart);
        }

        return "redirect:/cart";
    }
    
    @GetMapping("/place-order/{id}")
    public String placeOrder(@PathVariable Long id) {

        Cart cart = cartService.getCartItemById(id);

        if (cart != null) {

            Order order = new Order();

            order.setFoodName(cart.getFoodName());
            order.setPrice(cart.getPrice());
            order.setQuantity(cart.getQuantity());

            orderService.saveOrder(order);

            cartService.deleteCartItem(id);
        }

        return "redirect:/orders";
    }
}