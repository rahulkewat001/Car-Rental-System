package com.rahul.carrental.controller;

import com.rahul.carrental.entity.Car;
import com.rahul.carrental.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class CarController {

    @Autowired
    private CarService carService;

    @PostMapping
    public Car addCars(@RequestBody Car car) {
        return carService.addCar(car);
    }

    @GetMapping
    public List<Car> getCars() {
        return carService.getAllCars();
    }


}
