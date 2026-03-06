package ru.ivanov.restApi.services;

import org.hibernate.Hibernate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.ivanov.restApi.models.Measurement;
import ru.ivanov.restApi.models.Sensor;
import ru.ivanov.restApi.repositories.MeasurementRepository;
import ru.ivanov.restApi.repositories.SensorRepository;
import ru.ivanov.restApi.util.SensorNotExistsException;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class MeasurementService {
    private final MeasurementRepository measurementRepository;
    private final SensorRepository sensorRepository;

    public MeasurementService(MeasurementRepository measurementRepository, SensorRepository sensorRepository) {
        this.measurementRepository = measurementRepository;
        this.sensorRepository = sensorRepository;
    }

    @Transactional
    public void addMeasurement(Measurement measurement) {
        String sensorName = measurement.getSensor().getNameOfSensor();

        Sensor sensor = sensorRepository.findByNameOfSensor(sensorName)
                .orElseThrow(() -> new SensorNotExistsException(
                        "Sensor with name '" + sensorName + "' doesn't exist in database"
                ));

        measurement.setSensor(sensor);
        measurement.setRegistrationTime(Timestamp.from(Instant.now()));
        measurementRepository.save(measurement);
    }

    public List<Measurement> getAllMeasurement(){
        return measurementRepository.findAll();
    }

    public long countOfRainDays(){
        List<Measurement> measurements = measurementRepository.findAll();
        return measurements.stream().filter(Measurement::isItRain).count();
    }
}
