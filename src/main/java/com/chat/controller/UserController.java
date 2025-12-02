package com.chat.controller;

import com.chat.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final ChatService chatService;

    @GetMapping("/online")
    public ResponseEntity<List<Object>> getOnlineUsers() {
        return ResponseEntity.ok(chatService.getOnlineUsers());
    }
}