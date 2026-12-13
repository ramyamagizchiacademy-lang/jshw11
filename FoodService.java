package com.example.jpaj59.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.jpaj59.entity.Food;
import com.example.jpaj59.repository.FoodRepo;

@Service
public class FoodService {

    @Autowired
    FoodRepo repo;

    public String insertFood(Food f) {
        repo.save(f);
        return "Food Save Successfully";
    }

    public List<Food> viewFood() {
        return repo.findAll();
    }

    public String updateFood(Food f) {
        repo.save(f);
        return "Food Updated Successfully";
    }

    public String deleteFood(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Food Deleted SuccessFully";
        }
        return "Food Deleted SuccessFully";

    }

}
