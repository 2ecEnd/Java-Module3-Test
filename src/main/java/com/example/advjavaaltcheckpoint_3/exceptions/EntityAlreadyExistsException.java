package com.example.advjavaaltcheckpoint_3.exceptions;

public class EntityAlreadyExistsException extends RuntimeException{
    public EntityAlreadyExistsException(String entityName, String fieldName, Object fieldValue) {
        super(String.format("%s уже существует с таким %s: %s", entityName, fieldName, fieldValue));
    }
}