package com.rahul.carrental.service;

import com.rahul.carrental.entity.Car;
import com.rahul.carrental.repository.carRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarServiceImp implements CarService{

    @Autowired
    private carRepository carRepository;


    public CarServiceImp(carRepository carRepository) {
        this.carRepository = carRepository;
    }


    @Override
    public Car addCar(Car car) {
        return carRepository.save(car);
    }

    @Override
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    @Override
    public Car geCarById(int id) {
        return carRepository.findById(id).get();
    }

}
