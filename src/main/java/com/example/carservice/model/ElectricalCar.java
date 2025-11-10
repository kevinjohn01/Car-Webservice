package com.example.carservice.model;

import java.util.List;
import java.util.Map;

public class ElectricalCar extends Car implements ElectricPowered {
    private final int batteryCapacity;
    private final String chargingType;

    public ElectricalCar(String name, String engine, int wheels, int batteryCapacity, String chargingType, List<Part> parts) {
        super(name, engine, wheels, parts);
        this.batteryCapacity = batteryCapacity;
        this.chargingType = chargingType;
    }

    @Override
    public String getType() { return "electrical"; }

    @Override
    public int getBatteryCapacity() { return batteryCapacity; }

    @Override
    public String getChargingType() { return chargingType; }

    @Override
    public Map<String, Object> getExtras() {
        return Map.of("batteryCapacity", batteryCapacity, "chargingType", chargingType);
    }
}
