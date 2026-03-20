package com.danimo.inventory.common.application.exceptions;

public class EntityAlreadyExistException extends RuntimeException {
    public EntityAlreadyExistException(String message) {
        super("El establecimiento con nombre: "+message+" ya existe");
    }
}
