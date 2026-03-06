package ru.ivanov.restApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.ivanov.restApi.models.Measurement;
import ru.ivanov.restApi.models.Sensor;

@Repository
public interface MeasurementRepository extends JpaRepository<Measurement, Integer> {

}
