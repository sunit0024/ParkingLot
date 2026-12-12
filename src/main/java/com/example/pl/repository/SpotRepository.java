package com.example.pl.repository;

import com.example.pl.model.Spot;
import com.example.pl.model.SpotStatus;
import com.example.pl.model.SpotType;

import java.util.*;

public class SpotRepository {
    private final Map<String, Spot> spotMap = new HashMap<>();

    public Spot save(Spot spot){
        spotMap.put(spot.getId(), spot);
        return spot;
    }

    public Optional<Spot> findById(String spotId){
        return Optional.ofNullable(spotMap.get(spotId));
    }

    public Spot findAvailableSpot(SpotType spotType){
        for(Map.Entry<String, Spot> entry : spotMap.entrySet()){
            Spot spot = entry.getValue();
            if(spot.getSpotType().equals(spotType) && spot.getStatus().equals(SpotStatus.AVAILABLE))
                return spot;
        }

        return null;
    }
}
