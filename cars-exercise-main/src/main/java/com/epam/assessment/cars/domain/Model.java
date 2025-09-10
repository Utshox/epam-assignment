package com.epam.assessment.cars.domain;

public class Model implements Comparable<Model> {

    private final String manufacturer;
    private final String modelName;
    private final int power;

    public Model(String manufacturer, String modelName, int power) {
        this.manufacturer = manufacturer;
        this.modelName = modelName;
        this.power = power;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getModelName() {
        return modelName;
    }

    public int getPower() {
        return power;
    }

    @Override
    public int compareTo(Model other) {
        int cmp = this.manufacturer.compareTo(other.manufacturer);
        if (cmp != 0) return cmp;
        return this.modelName.compareTo(other.modelName);
    }

    @Override
    public String toString() {
        return "Model{" +
                "manufacturer='" + manufacturer + '\'' +
                ", modelName='" + modelName + '\'' +
                ", power=" + power +
                '}';
    }
}
