package com.example.pl;

import com.example.pl.model.*;
import com.example.pl.repository.SpotRepository;
import com.example.pl.repository.TicketRepository;
import com.example.pl.service.SpotService;
import com.example.pl.service.TicketService;
import com.example.pl.strategy.FourWheelerStrategy;
import com.example.pl.strategy.PriceStrategyFactory;
import com.example.pl.strategy.TwoWheelerStrategy;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class PlApplication {

    public static void main(String[] args) throws InterruptedException {
        SpringApplication.run(PlApplication.class, args);

        SpotService spotService = new SpotService(new SpotRepository());
        PriceStrategyFactory strategyFactory = new PriceStrategyFactory(List.of(
                new TwoWheelerStrategy(),
                new FourWheelerStrategy()
        ));

        TicketService ticketService = new TicketService(spotService, new TicketRepository(), strategyFactory);

        Spot s1 = spotService.createSpot(SpotType.TWO_WHEELER);
        Spot s2 = spotService.createSpot(SpotType.TWO_WHEELER);
        Spot s3 = spotService.createSpot(SpotType.FOUR_WHEELER);
        Spot s4 = spotService.createSpot(SpotType.FOUR_WHEELER);

        Spot spot1 = spotService.findAvailableSpot(VehicleType.TWO_WHEELER);
        Ticket t1 = ticketService.reserve("ABC01", VehicleType.TWO_WHEELER, spot1.getId());

        Spot spot2 = spotService.findAvailableSpot(VehicleType.TWO_WHEELER);
        Ticket t2 = ticketService.reserve("ABC02", VehicleType.TWO_WHEELER, spot2.getId());

        Spot spot3 = spotService.findAvailableSpot(VehicleType.TWO_WHEELER);
        Ticket t3 = ticketService.reserve("ABC03", VehicleType.TWO_WHEELER, spot3.getId());

        Spot spot4 = spotService.findAvailableSpot(VehicleType.FOUR_WHEELER);
        Ticket t4 = ticketService.reserve("ABC04", VehicleType.TWO_WHEELER, spot4.getId());

        Thread.currentThread().sleep(2000);
        System.out.println(ticketService.vacate(t1.id(), "ABC01"));

        Thread.currentThread().sleep(2000);
        System.out.println(ticketService.vacate(t2.id(), "ABC02"));

        Thread.currentThread().sleep(2000);
        System.out.println(ticketService.vacate(t3.id(), "ABC03"));

        Thread.currentThread().sleep(2000);
        System.out.println(ticketService.vacate(t4.id(), "ABC04"));

        Spot spot5 = spotService.findAvailableSpot(VehicleType.FOUR_WHEELER);
        Ticket t5 = ticketService.reserve("ABC05", VehicleType.TWO_WHEELER, spot1.getId());

        System.out.println(ticketService.vacate(t5.id(), "ABC05"));
    }

}
