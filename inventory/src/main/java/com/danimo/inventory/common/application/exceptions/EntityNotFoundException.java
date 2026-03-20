package com.danimo.inventory.common.application.exceptions;

public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String message) {
        super(message);
    }

    public EntityNotFoundException(Class clazz) {
        super(String.format("Entity of type {} not found", clazz.getCanonicalName()));
    }
}
