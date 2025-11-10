package com.example.carservice.model;

import java.util.List;

public class TwoWheelsCar extends Car {
    public TwoWheelsCar(String name, String engine, List<Part> parts) {
        super(name, engine, 2, parts);
    }

    @Override
    public String getType() { return "twowheels"; }
}
