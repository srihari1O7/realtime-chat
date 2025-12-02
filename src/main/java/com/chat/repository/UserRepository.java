package com.chat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chat.entity.User;
import java.util.List;

public interface UserRepository extends JpaRepository<User, String> {
    List<User> findByStatus(String status);
}