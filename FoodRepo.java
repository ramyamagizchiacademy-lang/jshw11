package com.example.jpaj59.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.jpaj59.entity.Food;

@Repository
public interface FoodRepo extends JpaRepository<Food, Integer> {

}