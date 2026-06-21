package com.farook.foodhub.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farook.foodhub.entity.Cart;
import com.farook.foodhub.repository.CartRepository;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    public Cart saveCart(Cart cart) {
        return cartRepository.save(cart);
    }

    public List<Cart> getAllCartItems() {
        return cartRepository.findAll();
    }
    
    public Cart getCartItemById(Long id) {

        return cartRepository.findById(id).orElse(null);

    }
    
    public Cart updateCartItem(Cart cart) {

        return cartRepository.save(cart);

    }
    
    public void deleteCartItem(Long id) {

        cartRepository.deleteById(id);

    }
    
    public double getTotalPrice() {

        List<Cart> cartItems = cartRepository.findAll();

        double total = 0;

        for (Cart item : cartItems) {

            total = total + (item.getPrice() * item.getQuantity());

        }

        return total;
    }
}