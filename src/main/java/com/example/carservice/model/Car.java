package com.example.carservice.model;

import java.util.List;
import java.util.Map;

/**
 * Abstract base class for car. Specific type of car can extend this
 * Contains parts as required by the specification.
 */
public abstract class Car {
    protected String name;
    protected String engine;
    protected int wheels;
    protected List<Part> parts;

    protected Car(String name, String engine, int wheels, List<Part> parts) {
        this.name = name;
        this.engine = engine;
        this.wheels = wheels;
        this.parts = parts;
    }

    public abstract String getType();

    public String getName() { return name; }
    public String getEngine() { return engine; }
    public int getWheels() { return wheels; }
    public List<Part> getParts() { return parts; }

    public Map<String, Object> getExtras() {
        return Map.of();
    }
}
