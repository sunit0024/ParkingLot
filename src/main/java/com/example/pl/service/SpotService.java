package com.example.pl.service;

import com.example.pl.exception.NotFoundException;
import com.example.pl.exception.ParkingLotFullException;
import com.example.pl.exception.ValidationException;
import com.example.pl.model.Spot;
import com.example.pl.model.SpotStatus;
import com.example.pl.model.SpotType;
import com.example.pl.model.VehicleType;
import com.example.pl.repository.SpotRepository;

import java.util.List;

public class SpotService {
    private final SpotRepository spotRepository;
    private List<SpotType> spotList;

    public SpotService(SpotRepository spotRepository) {
        this.spotRepository = spotRepository;
        spotList = List.of(SpotType.TWO_WHEELER, SpotType.FOUR_WHEELER);
    }

    public Spot createSpot(SpotType type){
        return spotRepository.save(new Spot(type));
    }

    public Spot getSpot(String spotId){
        return spotRepository.findById(spotId).
                orElseThrow(() -> new NotFoundException("Spot not found for id: " + spotId));
    }

    private SpotType getSpot(VehicleType vehicleType){
        for(SpotType type : spotList){
            if(type.toString().equals(vehicleType.toString()))
                return type;
        }
        return spotList.get(spotList.size()-1);
    }

    public Spot findAvailableSpot(VehicleType vehicleType){
        SpotType vehicle = getSpot(vehicleType);

        for(int i=spotList.indexOf(vehicle);i<spotList.size();i++){
            Spot spot = spotRepository.findAvailableSpot(spotList.get(i));
            if(spot != null)
                return spot;
        }
        throw new ParkingLotFullException("No space found for the vehicle type: " + vehicleType);
    }

    public void validateSpot(VehicleType vehicleType, String spotId){
        Spot spot = getSpot(spotId);
        SpotType spotType = getSpot(vehicleType);
        if(spotList.indexOf(spotType) > spotList.indexOf(spot.getSpotType()) || !spot.getStatus().equals(SpotStatus.AVAILABLE)){
            throw new ValidationException("validation exception");
        }
    }

    public void markAvailable(String spotId) {
        Spot spot = getSpot(spotId);
        spot.markAvailable();
    }

    public void markOccupied(String spotId) {
        Spot spot = getSpot(spotId);
        spot.markOccupied();
    }
}
