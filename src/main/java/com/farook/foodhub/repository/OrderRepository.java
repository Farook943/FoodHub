package com.farook.foodhub.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.farook.foodhub.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}