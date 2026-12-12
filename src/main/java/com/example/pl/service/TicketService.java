package com.example.pl.service;

import com.example.pl.exception.NotFoundException;
import com.example.pl.exception.ValidationException;
import com.example.pl.model.PriceStrategyType;
import com.example.pl.model.SpotType;
import com.example.pl.model.Ticket;
import com.example.pl.model.VehicleType;
import com.example.pl.repository.TicketRepository;
import com.example.pl.strategy.PriceStrategyFactory;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class TicketService {
    private final SpotService spotService;
    private final TicketRepository ticketRepository;
    private final PriceStrategyFactory priceStrategyFactory;
    private List<SpotType> spotList;

    public TicketService(SpotService spotService, TicketRepository ticketRepository, PriceStrategyFactory factory) {
        this.spotService = spotService;
        this.ticketRepository = ticketRepository;
        spotList = List.of(SpotType.TWO_WHEELER, SpotType.FOUR_WHEELER);
        this.priceStrategyFactory = factory;
    }

    public synchronized Ticket reserve(String vehicleId, VehicleType vehicleType, String spotId){
        // validate spot
        spotService.validateSpot(vehicleType, spotId);

        // vacate it
        spotService.markOccupied(spotId);

        Ticket ticket = new Ticket(vehicleId, vehicleType, spotId, LocalDateTime.now());
        return ticketRepository.save(ticket);
    }

    public Ticket getTicket(String ticketId){
        return ticketRepository.findById(ticketId).
                orElseThrow(() -> new NotFoundException("Ticket not found for id: " + ticketId));
    }

    private void validateTicket(Ticket ticket, String vehicleId){
        if(!vehicleId.equals(ticket.vehicleId()))
            throw new ValidationException("Invalid vechile and ticket");
    }

    private PriceStrategyType getStrategyType(VehicleType type){
        if(type.toString().equals(PriceStrategyType.TWO_WHEELER))
            return PriceStrategyType.TWO_WHEELER;
        return PriceStrategyType.FOUR_WHEELER;
    }

    public synchronized int vacate(String ticketId, String vehicleId){
        // validate ticket and vehicle
        Ticket ticket = getTicket(ticketId);
        validateTicket(ticket, vehicleId);

        spotService.markAvailable(ticket.spotId());
        long duration = Duration.between(ticket.time(), LocalDateTime.now()).toSeconds();

        return priceStrategyFactory.getStrategy(getStrategyType(ticket.vehicleType())).calculate((int)duration);
    }
}
