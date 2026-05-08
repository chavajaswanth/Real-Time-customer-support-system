package com.supportsystem.chatsystem.service;

import com.supportsystem.chatsystem.model.Message;
import com.supportsystem.chatsystem.model.Ticket;
import com.supportsystem.chatsystem.model.TicketStatus;
import com.supportsystem.chatsystem.repository.MessageRepository;
import org.springframework.stereotype.Service;
import com.supportsystem.chatsystem.repository.TicketRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final TicketRepository ticketRepository;
    private final BotService botService;

    public MessageService(MessageRepository messageRepository,
                          TicketRepository ticketRepository,
                          BotService botService) {
        this.messageRepository = messageRepository;
        this.ticketRepository = ticketRepository;
        this.botService = botService;
    }

    public Message addMessage(Message message) {

        Long ticketId = message.getTicket().getId();

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        if (ticket.getStatus() == TicketStatus.CLOSED) {
            throw new RuntimeException("Cannot add message to a closed ticket");
        }

        message.setTicket(ticket); // attach managed entity
        message.setTimestamp(LocalDateTime.now());

        Message savedMessage = messageRepository.save(message);

        if (ticket.getStatus() == TicketStatus.BOT_HANDLING
                && message.getSenderName().equalsIgnoreCase("CUSTOMER")) {

            String contentLower = message.getContent().toLowerCase();

            // ESCALATION CONDITION
            if (contentLower.contains("agent")) {

                ticket.setStatus(TicketStatus.ASSIGNED);
                ticketRepository.save(ticket);

                Message botMessage = new Message();
                botMessage.setTicket(ticket);
                botMessage.setSenderName("BOT");
                botMessage.setContent("You are now connected to a human agent.");
                botMessage.setTimestamp(LocalDateTime.now());

                messageRepository.save(botMessage);

            } else {

                String botReplyText = botService.generateReply(message.getContent());

                Message botMessage = new Message();
                botMessage.setTicket(ticket);
                botMessage.setSenderName("BOT");
                botMessage.setContent(botReplyText);
                botMessage.setTimestamp(LocalDateTime.now());

                messageRepository.save(botMessage);
            }
        }

        // If sender is AGENT, validate assignment
        if (message.getSenderName().equalsIgnoreCase("AGENT")) {

            if (ticket.getStatus() != TicketStatus.ASSIGNED) {
                throw new RuntimeException("Ticket is not assigned to any agent.");
            }

            if (ticket.getAssignedAgent() == null) {
                throw new RuntimeException("No agent assigned to this ticket.");
            }


        }
        return savedMessage;
    }

    public List<Message> getMessagesByTicket(Long ticketId) {
        return messageRepository.findByTicketId(ticketId);
    }
}