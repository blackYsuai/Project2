package ru.ivanov.restApi.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import ru.ivanov.restApi.models.Sensor;

public class MeasurementDTO {
    @Min(value = -100)
    @Max(value = 100)
    @NotNull
    private Double valueOfTemperature;

    @NotNull
    private Boolean isItRain;

    @Valid
    @NotNull
    private SensorDTO sensor;

    public Double getValueOfTemperature() {
        return valueOfTemperature;
    }

    public void setValueOfTemperature(Double valueOfTemperature) {
        this.valueOfTemperature = valueOfTemperature;
    }

    public Boolean getIsItRain() {
        return isItRain;
    }

    public void setItRain(Boolean itRain) {
        isItRain = itRain;
    }

    public SensorDTO getSensor() {
        return sensor;
    }

    public void setSensor(SensorDTO sensor) {
        this.sensor = sensor;
    }
}
