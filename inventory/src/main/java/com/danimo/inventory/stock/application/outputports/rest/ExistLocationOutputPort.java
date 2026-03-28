package com.danimo.inventory.stock.application.outputports.rest;

import java.util.UUID;

public interface ExistLocationOutputPort {
    boolean existLocation(UUID location);
}
