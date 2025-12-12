package com.example.flightticketsystem.controller;

import com.example.flightticketsystem.common.Result;
import com.example.flightticketsystem.entity.Ticket;
import com.example.flightticketsystem.service.TicketService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ticket")
public class TicketController {

    @Resource
    private TicketService ticketService;

    @GetMapping("/search")
    public Result searchTickets(
            @RequestParam String departureLocation,
            @RequestParam String arrivalLocation,
            @RequestParam String departureDate) {
        try {
            List<Ticket> tickets = ticketService.searchTickets(departureLocation, arrivalLocation, departureDate);
            return Result.success(tickets);
        } catch (Exception e) {
            return Result.error("未查询到符合条件的机票!");
        }
    }

    @PostMapping("/buy/{flightNumber}")
    public Result buyTicket(@PathVariable("flightNumber") String flightNumber, @RequestParam String userId) {
        return Result.success(ticketService.buyTicket(flightNumber, userId));

    }

    @DeleteMapping("/cancel/{orderId}")
    public Result cancelTicket(@PathVariable("orderId") String orderId) {
        return Result.success(ticketService.cancelTicket(orderId));
    }
}
