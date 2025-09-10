package com.epam.assessment.cars.domain;

public class ElectricModel extends Model {

    public ElectricModel(String manufacturer, String modelName, int power, int batteryCapacity, int energyConsumption) {
        super(manufacturer, modelName, power);
        this.batteryCapacity = batteryCapacity;
        this.energyConsumption = energyConsumption;
    }

    private final int batteryCapacity;
    private final int energyConsumption;

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    public int getEnergyConsumption() {
        return energyConsumption;
    }

    @Override
    public String toString() {
        return "ElectricModel{" +
                "manufacturer='" + getManufacturer() + '\'' +
                ", modelName='" + getModelName() + '\'' +
                ", power=" + getPower() +
                ", batteryCapacity=" + batteryCapacity +
                ", energyConsumption=" + energyConsumption +
                '}';
    }
}
