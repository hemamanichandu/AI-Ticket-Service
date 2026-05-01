package com.example.ticket_service.controller;


import com.example.ticket_service.model.Ticket;
import com.example.ticket_service.service.TicketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Ticket create(@RequestBody Ticket ticket) {
        return service.createTicket(ticket);
    }

    @GetMapping("/all")
    public List<Ticket> getAll() {
        return service.getAll();
    }
}