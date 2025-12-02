package com.chat.service;

import com.chat.dto.ChatMessage;
import com.chat.entity.Message;
import com.chat.entity.User;
import com.chat.repository.MessageRepository;
import com.chat.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    
    // Inject the Redis Template we created in the last step
    private final RedisTemplate<String, Object> redisTemplate;
    
    // Key to store online users in Redis
    private static final String ONLINE_USERS_KEY = "ONLINE_USERS";

    public void saveMessage(ChatMessage chatMessage) {
        Message message = new Message();
        message.setSenderId(chatMessage.getSender());
        message.setRecipientId(chatMessage.getRecipient());
        message.setContent(chatMessage.getContent());
        message.setTimestamp(new java.util.Date());
        messageRepository.save(message);
    }

    public void connect(User user) {
        
        user.setStatus("ONLINE");
        userRepository.save(user);
        
        
        redisTemplate.opsForHash().put(ONLINE_USERS_KEY, user.getUsername(), user);
    }

    public void disconnect(User user) {
        
        var storedUser = userRepository.findById(user.getUsername()).orElse(null);
        if (storedUser != null) {
            storedUser.setStatus("OFFLINE");
            userRepository.save(storedUser);
        }
        
        
        redisTemplate.opsForHash().delete(ONLINE_USERS_KEY, user.getUsername());
    }
    
    public List<Object> getOnlineUsers() {
       
        return redisTemplate.opsForHash().values(ONLINE_USERS_KEY);
    }
}