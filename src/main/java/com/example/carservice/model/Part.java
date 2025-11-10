package com.example.carservice.model;

/* Part of the car, has name and function */
public class Part {
    private String name;
    private String function;

    public Part() {}

    public Part(String name, String function) {
        this.name = name;
        this.function = function;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getFunction() { return function; }
    public void setFunction(String function) { this.function = function; }
}
