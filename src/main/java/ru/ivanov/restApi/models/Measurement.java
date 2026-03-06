package ru.ivanov.restApi.models;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.List;

@Entity
@Table(name = "measurements")
public class Measurement {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "value")
    private double valueOfTemperature;

    @Column(name = "raining")
    private boolean isItRain;

    @Column(name = "registration_time")
    private Timestamp registrationTime;

    @ManyToOne
    @JoinColumn(name = "id_sensor", referencedColumnName = "id")
    private Sensor sensor;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getValueOfTemperature() {
        return valueOfTemperature;
    }

    public void setValueOfTemperature(double valueOfTemperature) {
        this.valueOfTemperature = valueOfTemperature;
    }

    public boolean isItRain() {
        return isItRain;
    }

    public void setItRain(boolean itRain) {
        isItRain = itRain;
    }

    public Timestamp getRegistrationTime() {
        return registrationTime;
    }

    public void setRegistrationTime(Timestamp registrationTime) {
        this.registrationTime = registrationTime;
    }

    public Sensor getSensor() {
        return sensor;
    }

    public void setSensor(Sensor sensor) {
        this.sensor = sensor;
    }
}
