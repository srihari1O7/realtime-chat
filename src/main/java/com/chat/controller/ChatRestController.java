package com.chat.controller;

import com.chat.entity.Message;
import com.chat.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class ChatRestController {

    private final MessageRepository messageRepository;

    // 1. Get chat history between two users
    // URL Example: http://localhost:8080/api/messages/Alice/Bob
    @GetMapping("/{senderId}/{recipientId}")
    public ResponseEntity<List<Message>> getChatHistory(
            @PathVariable String senderId, 
            @PathVariable String recipientId) {
            
        return ResponseEntity.ok(messageRepository.findBySenderIdAndRecipientId(senderId, recipientId));
    }

    // 2. NEW ENDPOINT: Get ALL messages (regardless of sender/recipient)
    // URL Example: http://localhost:8080/api/messages/all
    @GetMapping("/all")
    public ResponseEntity<List<Message>> getAllMessages() {
        return ResponseEntity.ok(messageRepository.findAll());
    }
}