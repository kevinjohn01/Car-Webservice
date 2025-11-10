package com.example.carservice.dto;

import java.util.List;
import java.util.Map;

public class CarDto {
    private String name;
    private String type;
    private String engine;
    private int wheels;
    private List<PartDto> parts;
    private Map<String, Object> extras;

    public CarDto() {}

    public CarDto(String name, String type, String engine, int wheels, List<PartDto> parts, Map<String, Object> extras) {
        this.name = name;
        this.type = type;
        this.engine = engine;
        this.wheels = wheels;
        this.parts = parts;
        this.extras = extras;
    }

    public static class PartDto {
        private String name;
        private String function;
        public PartDto() {}
        public PartDto(String name, String function) { this.name = name; this.function = function; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getFunction() { return function; }
        public void setFunction(String function) { this.function = function; }
    }

    // getters & setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getEngine() { return engine; }
    public void setEngine(String engine) { this.engine = engine; }
    public int getWheels() { return wheels; }
    public void setWheels(int wheels) { this.wheels = wheels; }
    public List<PartDto> getParts() { return parts; }
    public void setParts(List<PartDto> parts) { this.parts = parts; }
    public Map<String, Object> getExtras() { return extras; }
    public void setExtras(Map<String, Object> extras) { this.extras = extras; }
}
