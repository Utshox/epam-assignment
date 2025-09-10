package com.epam.assessment.cars.logic;

import com.epam.assessment.cars.domain.Model;
import com.epam.assessment.cars.domain.ElectricModel;
import com.epam.assessment.cars.domain.RegularModel;

public class ModelParser {
    public static Model parse(String line) {
        String[] parts = line.split(",");
        if (parts.length == 0) {
            throw new IllegalArgumentException("Invalid number of parameters. Expected 6, received: 0");
        }
        String type = parts[0];
        if (!"Regular".equals(type) && !"Electric".equals(type)) {
            throw new IllegalArgumentException("Unknown type: " + type);
        }

        if (parts.length != 6) {
            throw new IllegalArgumentException("Invalid number of parameters. Expected 6, received: " + parts.length);
        }

        String manufacturer = parts[1];
        String modelName = parts[2];
        int power = Integer.parseInt(parts[3]);

        if ("Regular".equals(type)) {
            int engineDisp = Integer.parseInt(parts[4]);
            double fuelCons = Double.parseDouble(parts[5]);
            return new RegularModel(manufacturer, modelName, power, engineDisp, fuelCons);
        } else {
            int batteryCapacity = Integer.parseInt(parts[4]);
            int energyConsumption = Integer.parseInt(parts[5]);
            return new ElectricModel(manufacturer, modelName, power, batteryCapacity, energyConsumption);
        }
    }
}
