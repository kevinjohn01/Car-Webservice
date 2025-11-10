package com.example.carservice.service;

import com.example.carservice.model.Car;
import com.example.carservice.model.Part;
import com.example.carservice.model.TwoWheelsCar;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TwoWheelsCarCreator implements CarCreator {
    @Override
    public boolean supports(String type) {
        return "twowheels".equalsIgnoreCase(type) || "2wheels".equalsIgnoreCase(type);
    }

    @Override
    public Car create() {
        List<Part> parts = List.of(
                new Part("Engine", "Provides power"),
                new Part("Handlebar", "Steering control"),
                new Part("Wheels", "Front and rear wheels"),
                new Part("Chain", "Transfers power to rear wheel")
        );
        return new TwoWheelsCar("Yamaha NMAX", "155cc", parts);
    }
}
