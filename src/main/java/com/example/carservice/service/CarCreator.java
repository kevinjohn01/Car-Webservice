package com.example.carservice.service;

import com.example.carservice.model.Car;

/* Creator interface — each implementation knows how to create a specific Car type */
public interface CarCreator {
    boolean supports(String type);
    Car create();
}
