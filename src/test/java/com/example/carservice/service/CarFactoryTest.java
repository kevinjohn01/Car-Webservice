package com.example.carservice.service;

import com.example.carservice.exception.CarNotFoundException;
import com.example.carservice.model.Car;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CarFactoryTest {

    private CarFactory carFactory;

    @BeforeEach
    void setUp() {
        // Inisialisasi factory dengan semua creator yang kamu punya
        carFactory = new CarFactory(List.of(
                new ElectricalCarCreator(),
                new TwoWheelsCarCreator(),
                new SportCarCreator()
        ));
    }

    @Test
    void testCreateCar_Electrical() {
        Car car = carFactory.createCar("electrical");
        assertNotNull(car);
        assertEquals("Tesla Model 3", car.getName());
    }

    @Test
    void testCreateCar_TwoWheels() {
        Car car = carFactory.createCar("2wheels");
        assertNotNull(car);
        assertEquals("Yamaha NMAX", car.getName());
    }

    @Test
    void testCreateCar_Sport() {
        Car car = carFactory.createCar("sport");
        assertNotNull(car);
        assertEquals("Ferrari F8", car.getName());
    }

    @Test
    void testCreateCar_InvalidType() {
        assertThrows(CarNotFoundException.class, () -> carFactory.createCar("truck"));
    }
}
