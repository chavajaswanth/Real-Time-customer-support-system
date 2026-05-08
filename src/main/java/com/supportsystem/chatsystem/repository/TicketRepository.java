package com.supportsystem.chatsystem.repository;

import com.supportsystem.chatsystem.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}