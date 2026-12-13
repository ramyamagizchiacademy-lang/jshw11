package com.example.jpaj59.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.jpaj59.entity.Food;
import com.example.jpaj59.service.FoodService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/food")
public class FoodController {

    @Autowired
    FoodService service;

    @PostMapping("/insert")
    public String insertFood(@RequestBody Food f) {
        return service.insertFood(f);
    }

    @GetMapping("/view")
    public List<Food> viewFood() {
        return service.viewFood();
    }

    @PutMapping("/update")
    public String updateFood(@RequestBody Food f) {
        return service.updateFood(f);
    }
    
    @DeleteMapping("/delete/{id}")
    public String deleteFood(@PathVariable int id){
        return service.deleteFood(id);
    }

}
