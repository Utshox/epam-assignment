package com.epam.assessment.cars.logic;

import com.epam.assessment.cars.domain.ElectricModel;
import com.epam.assessment.cars.domain.Model;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ModelsCollection {

    private final List<Model> models = new ArrayList<>();

    public void readFromFile(String filePath) {
        models.clear();
        Path path = Path.of(filePath);
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                models.add(ModelParser.parse(line.trim()));
            }
        } catch (IOException e) {
            throw new RuntimeException("Error occurred while reading file: " + filePath);
        }
    }

    public Optional<Model> getModel(String manufacturer, String modelName) {
        return models.stream()
                .filter(m -> m.getManufacturer().equals(manufacturer) && m.getModelName().equals(modelName))
                .findFirst();
    }

    public List<ElectricModel> getElectricModelsByBatteryCapacity(int batteryCapacityLimit) {
        return models.stream()
                .filter(m -> m instanceof ElectricModel)
                .map(m -> (ElectricModel) m)
                .filter(em -> em.getBatteryCapacity() >= batteryCapacityLimit)
                .sorted()
                .collect(Collectors.toList());
    }
}
