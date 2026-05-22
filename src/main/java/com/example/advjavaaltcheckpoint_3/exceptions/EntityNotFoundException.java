package com.example.advjavaaltcheckpoint_3.exceptions;

public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String entityName, String fieldName, Object fieldValue) {
        super(String.format("%s с таким %s не найден: %s", entityName, fieldName, fieldValue));
    }
}
