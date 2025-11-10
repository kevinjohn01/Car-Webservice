package com.example.carservice.service;

import com.example.carservice.model.Car;
import com.example.carservice.model.ElectricalCar;
import com.example.carservice.model.Part;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ElectricalCarCreator implements CarCreator {
    @Override
    public boolean supports(String type) {
        return "electrical".equalsIgnoreCase(type);
    }

    @Override
    public Car create() {
        List<Part> parts = List.of(
                new Part("Battery", "Stores electrical energy"),
                new Part("Electric Motor", "Drives the wheels"),
                new Part("Charging Port", "Connects to power source")
        );
        return new ElectricalCar("Tesla", "electric motor", 4, 82, "Supercharger", parts);
    }
}
