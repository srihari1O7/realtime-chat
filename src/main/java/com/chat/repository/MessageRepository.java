package com.chat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chat.entity.Message;
import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    
    List<Message> findBySenderIdAndRecipientId(String senderId, String recipientId);
}