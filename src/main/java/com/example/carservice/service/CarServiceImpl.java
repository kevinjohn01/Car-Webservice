package com.example.carservice.service;

import com.example.carservice.model.Car;
import org.springframework.stereotype.Service;

@Service
public class CarServiceImpl implements CarService {
    private final CarFactory factory;

    public CarServiceImpl(CarFactory factory) {
        this.factory = factory;
    }

    @Override
    public Car getCarByType(String type) {
        return factory.createCar(type);
    }
}
