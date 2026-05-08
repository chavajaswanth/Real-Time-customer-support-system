package com.supportsystem.chatsystem.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String customerName;

    @Enumerated(EnumType.STRING)
    private TicketStatus status;


    @ManyToOne
    @JoinColumn(name = "assigned_agent_id")
    private User assignedAgent;
}