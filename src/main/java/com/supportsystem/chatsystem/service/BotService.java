package com.supportsystem.chatsystem.service;

import org.springframework.stereotype.Service;

@Service
public class BotService {

    public String generateReply(String message) {

        String lower = message.toLowerCase();

        if (lower.contains("login")) {
            return "Please try resetting your password using the 'Forgot Password' option.";
        }

        if (lower.contains("payment")) {
            return "Please check if the payment was deducted. If yes, wait 10 minutes and retry.";
        }

        if (lower.contains("delivery")) {
            return "Please check the order tracking page for delivery status.";
        }

        if (lower.contains("agent")) {
            return "Connecting you to a human agent...";
        }

        return "Sorry, I did not understand. Would you like to talk to an agent?";
    }
}