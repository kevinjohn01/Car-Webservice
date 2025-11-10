package com.example.carservice.service;

import com.example.carservice.exception.CarNotFoundException;
import com.example.carservice.model.Car;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CarFactory {
    private final List<CarCreator> creators;

    public CarFactory(List<CarCreator> creators) {
        this.creators = creators;
    }

    public Car createCar(String type) {
        return creators.stream()
                .filter(c -> c.supports(type))
                .findFirst()
                .map(CarCreator::create)
                .orElseThrow(() -> new CarNotFoundException("Car type '" + type + "' not recognized."));
    }
}
