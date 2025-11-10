package com.example.carservice.mapper;

import com.example.carservice.dto.CarDto;
import com.example.carservice.dto.CarDto.PartDto;
import com.example.carservice.model.Car;

import java.util.List;
import java.util.stream.Collectors;

public final class CarMapper {
    private CarMapper() {}

    public static CarDto toDto(Car car) {
        List<PartDto> parts = car.getParts().stream()
                .map(p -> new PartDto(p.getName(), p.getFunction()))
                .collect(Collectors.toList());

        return new CarDto(
                car.getName(),
                car.getType(),
                car.getEngine(),
                car.getWheels(),
                parts,
                car.getExtras()
        );
    }
}
