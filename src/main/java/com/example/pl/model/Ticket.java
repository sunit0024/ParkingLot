package com.example.pl.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record Ticket(String id, String vehicleId, VehicleType vehicleType, String spotId, LocalDateTime time) {
    public Ticket(String vehicleId, VehicleType vehicleType, String spotId, LocalDateTime time){
        this(UUID.randomUUID().toString(), vehicleId, vehicleType, spotId, time);
    }
}
