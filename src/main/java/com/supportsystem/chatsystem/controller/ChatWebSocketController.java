package com.supportsystem.chatsystem.controller;

import com.supportsystem.chatsystem.model.Message;
import com.supportsystem.chatsystem.service.MessageService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class ChatWebSocketController {

    private final MessageService messageService;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatWebSocketController(MessageService messageService,
                                   SimpMessagingTemplate messagingTemplate) {
        this.messageService = messageService;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/sendMessage")
    public void sendMessage(Message message) {

        Message savedMessage = messageService.addMessage(message);

        messagingTemplate.convertAndSend(
                "/topic/ticket/" + savedMessage.getTicket().getId(),
                savedMessage
        );

        // Fetch latest messages and broadcast bot reply if exists
        List<Message> messages = messageService
                .getMessagesByTicket(savedMessage.getTicket().getId());

        Message lastMessage = messages.get(messages.size() - 1);

        if (lastMessage.getSenderName().equals("BOT")) {
            messagingTemplate.convertAndSend(
                    "/topic/ticket/" + lastMessage.getTicket().getId(),
                    lastMessage
            );
        }
    }
}