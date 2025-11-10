package com.example.carservice.controller;

import com.example.carservice.exception.CarNotFoundException;
import com.example.carservice.model.Car;
import com.example.carservice.model.Part;
import com.example.carservice.service.CarService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CarController.class)
class CarControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CarService carService;

    @Test
    void testGetCarByType_Success() throws Exception {
        // Mock domain Car
        Car mockCar = Mockito.mock(Car.class);
        when(mockCar.getName()).thenReturn("Tesla Model 3");
        when(mockCar.getEngine()).thenReturn("electric motor");
        when(mockCar.getWheels()).thenReturn(4);
        when(mockCar.getParts()).thenReturn(List.of(
                new Part("Battery", "Stores energy"),
                new Part("Motor", "Drives wheels")
        ));

        when(carService.getCarByType("electrical")).thenReturn(mockCar);

        mockMvc.perform(get("/api/cars/electrical")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Tesla Model 3"))
                .andExpect(jsonPath("$.engine").value("electric motor"))
                .andExpect(jsonPath("$.wheels").value(4))
                .andExpect(jsonPath("$.parts[0].name").value("Battery"))
                .andExpect(jsonPath("$.parts[1].name").value("Motor"));
    }

    @Test
    void testGetCarByType_NotFound() throws Exception {
        when(carService.getCarByType(anyString())).thenThrow(new CarNotFoundException("Car type not recognized"));

        mockMvc.perform(get("/api/cars/unknown")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void testGetCarByType_BlankType_ShouldReturnBadRequest() throws Exception {
        mockMvc.perform(get("/api/cars/ ")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }
}
