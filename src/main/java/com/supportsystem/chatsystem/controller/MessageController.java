package com.supportsystem.chatsystem.controller;

import com.supportsystem.chatsystem.model.Message;
import com.supportsystem.chatsystem.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public Message addMessage(@RequestBody Message message) {
        return messageService.addMessage(message);
    }

    @GetMapping("/{ticketId}")
    public List<Message> getMessages(@PathVariable Long ticketId) {
        return messageService.getMessagesByTicket(ticketId);
    }
}