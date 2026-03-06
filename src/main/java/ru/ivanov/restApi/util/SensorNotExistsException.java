package ru.ivanov.restApi.util;

public class SensorNotExistsException extends RuntimeException {
    public SensorNotExistsException(String message) {
        super(message);
    }
}
