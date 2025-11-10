package com.example.carservice.controller;

import com.example.carservice.dto.CarDto;
import com.example.carservice.mapper.CarMapper;
import com.example.carservice.service.CarService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping(path = "/api/cars", produces = "application/json")
public class CarController {
    private final CarService carService;

    public CarController(CarService carService) { this.carService = carService; }

    @GetMapping("/{type}")
    public ResponseEntity<CarDto> getCarByType(@PathVariable @NotBlank String type) {
        var car = carService.getCarByType(type);
        var dto = CarMapper.toDto(car);
        return ResponseEntity.ok(dto);
    }
}
