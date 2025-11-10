package com.example.carservice.model;

/** Interface for electric-specific */
public interface ElectricPowered {
    int getBatteryCapacity();
    String getChargingType();
}
