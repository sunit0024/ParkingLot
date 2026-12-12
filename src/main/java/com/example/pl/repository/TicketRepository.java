package com.example.pl.repository;

import com.example.pl.model.Ticket;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class TicketRepository {
    private final Map<String, Ticket> ticketMap = new HashMap<>();

    public Ticket save(Ticket ticket){
        ticketMap.put(ticket.id(), ticket);
        return ticket;
    }

    public Optional<Ticket> findById(String ticketId){
        return Optional.ofNullable(ticketMap.get(ticketId));
    }
}
