package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.Message;


import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Integer>{
     /**
     * Finds all messages posted by a specific user
     * @param accountId 
     * @return list of messages 
     */
    List<Message> findByPostedBy(Integer accountId);
}