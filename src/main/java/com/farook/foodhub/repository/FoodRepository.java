package com.farook.foodhub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.farook.foodhub.entity.Food;

public interface FoodRepository extends JpaRepository<Food, Long> {

    List<Food> findByFoodNameContainingIgnoreCase(String keyword);
    
    List<Food> findByCategory(String category);

}

