package com.farook.foodhub.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farook.foodhub.entity.Food;
import com.farook.foodhub.repository.FoodRepository;

@Service
public class FoodService {

    @Autowired
    private FoodRepository foodRepository;

    public List<Food> getAllFoods() {
        return foodRepository.findAll();
    }
    
    public Food getFoodById(Long id) {

        return foodRepository.findById(id).orElse(null);

    }

    public Food saveFood(Food food) {
        return foodRepository.save(food);
    }
    
    public List<Food> searchFoods(String keyword) {

        return foodRepository
                .findByFoodNameContainingIgnoreCase(keyword);

    }
    
    public List<Food> getFoodsByCategory(String category) {

        return foodRepository.findByCategory(category);

    }
    
}