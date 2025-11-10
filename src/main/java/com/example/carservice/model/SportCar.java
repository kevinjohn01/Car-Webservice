package com.example.carservice.model;

import java.util.List;
import java.util.Map;

public class SportCar extends Car implements SportPerformance {
    private final int horsepower;
    private final double topSpeed;

    public SportCar(String name, String engine, int wheels, int horsepower, double topSpeed, List<Part> parts) {
        super(name, engine, wheels, parts);
        this.horsepower = horsepower;
        this.topSpeed = topSpeed;
    }

    @Override
    public String getType() { return "sport"; }

    @Override
    public int getHorsepower() { return horsepower; }

    @Override
    public double getTopSpeed() { return topSpeed; }

    @Override
    public Map<String, Object> getExtras() {
        return Map.of("horsepower", horsepower, "topSpeed", topSpeed);
    }
}
