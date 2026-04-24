package com.chatbot.service;

import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public String getReply(String message) {
        if (message == null || message.isEmpty()) {
            return "Invalid message";
        }

        message = message.toLowerCase();

        if (message.contains("hi") || message.contains("hello")) {
            return "Hello ";
        } else if (message.contains("bye")) {
            return "Goodbye ";
        } else if (message.contains("how are you")) {
            return "I'm just a bot, but I'm doing great! what about you..?";
        } else {
            return "I didn't understand that ";
        }
    }
}
