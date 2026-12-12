package com.example.pl.model;

import java.util.UUID;

public class Spot {
    private final String id;
    private final SpotType type;
    private SpotStatus status;

    public Spot(SpotType type){
        this.id = UUID.randomUUID().toString();
        this.type = type;
        status = SpotStatus.AVAILABLE;
    }

    public String getId(){
        return id;
    }

    public SpotType getSpotType(){
        return type;
    }

    public SpotStatus getStatus(){
        return status;
    }

    public void markAvailable(){
        this.status = SpotStatus.AVAILABLE;
    }

    public void markOccupied(){
        this.status = SpotStatus.OCCUPIED;
    }

    @Override
    public String toString(){
        return "TYPE: " + type + ", status: " + status;
    }
}
