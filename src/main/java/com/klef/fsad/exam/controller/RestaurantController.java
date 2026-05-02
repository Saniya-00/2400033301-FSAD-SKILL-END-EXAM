package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.entity.Restaurant;
import com.klef.fsad.exam.service.RestaurantService;

@RestController
public class RestaurantController
{
    @Autowired
    private RestaurantService service;

    @PostMapping("/addrestaurant")
    public Restaurant addRestaurant(@RequestBody Restaurant r)
    {
        return service.addRestaurant(r);
    }

    @GetMapping("/getrestaurants")
    public List<Restaurant> getRestaurants()
    {
        return service.getAllRestaurants();
    }
}