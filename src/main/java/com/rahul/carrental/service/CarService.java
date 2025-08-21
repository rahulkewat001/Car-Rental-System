package com.rahul.carrental.service;

import com.rahul.carrental.entity.Car;

import java.util.List;

public interface CarService {

    Car addCar(Car car);
    List<Car> getAllCars();
    Car geCarById(int id);
}
