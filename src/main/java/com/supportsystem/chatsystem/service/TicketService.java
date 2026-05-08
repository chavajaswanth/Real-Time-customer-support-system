package com.supportsystem.chatsystem.service;

import com.supportsystem.chatsystem.model.Ticket;
import com.supportsystem.chatsystem.model.TicketStatus;
import com.supportsystem.chatsystem.model.User;
import com.supportsystem.chatsystem.repository.TicketRepository;
import com.supportsystem.chatsystem.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.supportsystem.chatsystem.model.UserRole;
import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public TicketService(TicketRepository ticketRepository,UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    public Ticket createTicket(Ticket ticket) {
        ticket.setStatus(TicketStatus.BOT_HANDLING);
        return ticketRepository.save(ticket);
    }


    public Ticket closeTicket(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ticket.setStatus(TicketStatus.CLOSED);
        return ticketRepository.save(ticket);
    }

    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public Ticket assignTicket(Long ticketId, Long agentId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        User agent = userRepository.findById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        if (agent.getRole() != UserRole.AGENT) {
            throw new RuntimeException("User is not an agent");
        }

        ticket.setAssignedAgent(agent);
        ticket.setStatus(TicketStatus.ASSIGNED);

        return ticketRepository.save(ticket);
    }
}