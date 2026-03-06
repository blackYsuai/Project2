package ru.ivanov.restApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.ivanov.restApi.models.Sensor;

import java.util.Optional;

@Repository
public interface SensorRepository extends JpaRepository<Sensor, Integer> {
    boolean existsByNameOfSensor(String nameOfSensor);
    Optional<Sensor> findByNameOfSensor(String nameOfSensor);
}
