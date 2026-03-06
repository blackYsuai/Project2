package ru.ivanov.restApi.controllers;

import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.ivanov.restApi.dto.SensorDTO;
import ru.ivanov.restApi.models.Sensor;
import ru.ivanov.restApi.services.SensorService;

@RestController
@RequestMapping("/sensors")
public class SensorController {
    private final SensorService sensorService;
    private final ModelMapper modelMapper;

    @Autowired
    public SensorController(SensorService sensorService, ModelMapper modelMapper) {
        this.sensorService = sensorService;
        this.modelMapper = modelMapper;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addSensor(@RequestBody @Valid SensorDTO sensorDTO){
        Sensor sensor = modelMapper.map(sensorDTO, Sensor.class);
        sensorService.addNewSensor(sensor);
        return ResponseEntity.status(HttpStatus.OK).body("Sensor has been added");
    }
}
