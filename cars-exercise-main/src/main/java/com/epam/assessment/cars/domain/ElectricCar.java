package com.epam.assessment.cars.domain;

public class ElectricCar extends Car {
    private final ElectricModel electricModel;
    private int batteryLevel;

    public ElectricCar(String licensePlate, ElectricModel electricModel, int batteryLevel) {
        super(licensePlate, electricModel);
        this.electricModel = electricModel;
        this.batteryLevel = batteryLevel;
    }

    @Override
    public void drive(int distance) {
        if (distance < 0) throw new IllegalArgumentException("distance must be positive");

        double perKm = electricModel.getEnergyConsumption() / 100.0;
        double consumed = perKm * distance;
        int consumedInt = (int) Math.round(consumed);

        if (batteryLevel - consumedInt < 0) {
            throw new IllegalStateException("Insufficient battery");
        }

        System.out.println("Driving for " + distance + " km");
        addDistance(distance);
        batteryLevel -= consumedInt;
        System.out.println("    Odometer: " + getDistanceDriven() + " km");
        System.out.println("    Consumption: " + consumedInt + " kWh");
        System.out.println("    Battery level: " + batteryLevel + " kWh");
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }
}
