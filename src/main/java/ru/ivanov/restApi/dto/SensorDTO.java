package ru.ivanov.restApi.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class SensorDTO {
    @NotEmpty
    @Size(min = 3, max = 30, message = "Name should be from 3 to 30 characters")
    private String nameOfSensor;

    public String getNameOfSensor() {
        return nameOfSensor;
    }

    public void setNameOfSensor(String nameOfSensor) {
        this.nameOfSensor = nameOfSensor;
    }
}
