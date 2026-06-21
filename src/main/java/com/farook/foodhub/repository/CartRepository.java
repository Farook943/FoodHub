package com.farook.foodhub.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.farook.foodhub.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {

}