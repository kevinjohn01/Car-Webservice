package com.example.carservice.service;

import com.example.carservice.exception.CarNotFoundException;
import com.example.carservice.model.Car;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CarServiceImplTest {

    private CarFactory carFactory;
    private CarServiceImpl carService;

    @BeforeEach
    void setUp() {
        carFactory = mock(CarFactory.class);
        carService = new CarServiceImpl(carFactory);
    }

    @Test
    void testGetCarByType_ValidType() {
        Car mockCar = mock(Car.class);
        when(carFactory.createCar("electrical")).thenReturn(mockCar);

        Car result = carService.getCarByType("electrical");

        assertNotNull(result);
        verify(carFactory, times(1)).createCar("electrical");
    }

    @Test
    void testGetCarByType_InvalidType() {
        when(carFactory.createCar("unknown")).thenThrow(new CarNotFoundException("Car type not recognized"));

        assertThrows(CarNotFoundException.class, () -> carService.getCarByType("unknown"));
        verify(carFactory, times(1)).createCar("unknown");
    }
}
