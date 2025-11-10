package com.example.carservice.service;

import com.example.carservice.model.Car;

public interface CarService {
    Car getCarByType(String type);
}
