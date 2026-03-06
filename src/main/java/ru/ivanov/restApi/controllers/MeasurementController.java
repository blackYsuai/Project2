package ru.ivanov.restApi.controllers;

import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.ivanov.restApi.dto.MeasurementDTO;
import ru.ivanov.restApi.models.Measurement;
import ru.ivanov.restApi.services.MeasurementService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/measurements")
public class MeasurementController {
    private final MeasurementService measurementService;
    private final ModelMapper modelMapper;

    public MeasurementController(MeasurementService measurementService, ModelMapper modelMapper) {
        this.measurementService = measurementService;
        this.modelMapper = modelMapper;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addNewMeasurement(@RequestBody @Valid MeasurementDTO measurementDTO){
        Measurement measurement = modelMapper.map(measurementDTO, Measurement.class);
        measurementService.addMeasurement(measurement);
        return ResponseEntity.status(HttpStatus.OK).body("Measurement has been added");
    }

    @GetMapping()
    public ResponseEntity<List<MeasurementDTO>> getAllMeasurements(){
        List<Measurement> measurements = measurementService.getAllMeasurement();
        List<MeasurementDTO> measurementDTOS = measurements.stream().map(meas->modelMapper.map(meas, MeasurementDTO.class)).toList();
        return ResponseEntity.status(HttpStatus.OK).body(measurementDTOS);
    }

    @GetMapping("/rainyDaysCount")
    public ResponseEntity<Long> countOFRainyDays(){
        return ResponseEntity.status(HttpStatus.OK).body(measurementService.countOfRainDays());
    }
}
