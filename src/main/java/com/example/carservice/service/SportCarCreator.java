package com.example.carservice.service;

import com.example.carservice.model.Car;
import com.example.carservice.model.Part;
import com.example.carservice.model.SportCar;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SportCarCreator implements CarCreator {
    @Override
    public boolean supports(String type) {
        return "sport".equalsIgnoreCase(type);
    }

    @Override
    public Car create() {
        List<Part> parts = List.of(
                new Part("Engine", "Provides power"),
                new Part("Turbocharger", "Increases power"),
                new Part("Spoiler", "Increases downforce"),
                new Part("Racing Tires", "Improves grip")
        );
        return new SportCar("Lamborghini", "V8 engine", 4, 710, 340.5, parts);
    }
}
