package ru.ivanov.restApi.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.ivanov.restApi.models.Sensor;
import ru.ivanov.restApi.repositories.SensorRepository;
import ru.ivanov.restApi.util.SensorAlreadyExistsException;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Service
@Transactional(readOnly = true)
public class SensorService {
    private final SensorRepository sensorRepository;

    public SensorService(SensorRepository sensorRepository) {
        this.sensorRepository = sensorRepository;
    }

    @Transactional
    public void addNewSensor(Sensor sensor){
        if (sensorRepository.existsByNameOfSensor(sensor.getNameOfSensor())) {
            throw new SensorAlreadyExistsException(
                    "Sensor with name '" + sensor.getNameOfSensor() + "' already exists"
            );
        }
        sensor.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
        sensorRepository.save(sensor);
    }
}
