package com.chat.controller;

import com.chat.dto.ChatMessage;
import com.chat.entity.User;
import com.chat.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;

    // 1. PUBLIC MESSAGE
    @MessageMapping("/chat.sendMessage")
    @SendTo("/topic/public")
    public ChatMessage sendMessage(@Payload ChatMessage chatMessage) {
        chatService.saveMessage(chatMessage);
        return chatMessage;
    }

    // 2. PRIVATE MESSAGE (FIXED)
    @MessageMapping("/chat.sendPrivateMessage")
    public void sendPrivateMessage(@Payload ChatMessage chatMessage) {
        chatService.saveMessage(chatMessage);
        
        // FIX: We send to a dynamic topic specifically for the recipient
        // Example: /topic/private.Bob
        messagingTemplate.convertAndSend(
            "/topic/private." + chatMessage.getRecipient(), 
            chatMessage
        );
    }

    // 3. USER CONNECT
    @MessageMapping("/chat.addUser")
    @SendTo("/topic/public")
    public ChatMessage addUser(@Payload ChatMessage chatMessage, 
                               SimpMessageHeaderAccessor headerAccessor) {
        headerAccessor.getSessionAttributes().put("username", chatMessage.getSender());
        
        User user = new User();
        user.setUsername(chatMessage.getSender());
        user.setFullName(chatMessage.getSender()); 
        chatService.connect(user);
        
        return chatMessage;
    }
}