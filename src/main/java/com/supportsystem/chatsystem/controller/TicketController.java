package com.supportsystem.chatsystem.controller;

import com.supportsystem.chatsystem.model.Ticket;
import com.supportsystem.chatsystem.service.TicketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public Ticket createTicket(@RequestBody Ticket ticket) {
        return ticketService.createTicket(ticket);
    }

    @PutMapping("/{id}/close")
    public Ticket closeTicket(@PathVariable Long id) {
        return ticketService.closeTicket(id);
    }

    @GetMapping("/{id}")
    public Ticket getTicketById(@PathVariable Long id) {
        return ticketService.getTicketById(id);
    }
    @GetMapping
    public List<Ticket> getAllTickets() {
        return ticketService.getAllTickets();
    }

    @PutMapping("/{ticketId}/assign/{agentId}")
    public Ticket assignTicket(@PathVariable Long ticketId,
                               @PathVariable Long agentId) {
        return ticketService.assignTicket(ticketId, agentId);
    }
}