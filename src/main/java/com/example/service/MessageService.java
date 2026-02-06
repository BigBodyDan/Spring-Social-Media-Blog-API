package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Message;
import com.example.repository.MessageRepository;

import java.util.List;

@Service
public class MessageService {
    private final MessageRepository messageRepository;
    private final AccountService accountService;

    @Autowired
    public MessageService(MessageRepository messageRepository, AccountService accountService) {
        this.messageRepository = messageRepository;
        this.accountService = accountService;
    }

    /**
     * Creates a new message
     * @param message
     * @return the created message, or null if creation failed
     */
    public Message createMessage(Message message) {
        if (message.getMessageText() == null || message.getMessageText().trim().isEmpty() || message.getMessageText().length() > 255) {
            return null;
        }

        if (!accountService.accountExists(message.getPostedBy())) {
            return null;
        }

        return messageRepository.save(message);
    }

    /**
     * Gets all messages
     * @return list of all messages
     */
    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }

    /**
     * Gets a message by ID
     * @param messageId 
     * @return the message if found, null otherwise
     */
    public Message getMessageById(Integer messageId) {
        return messageRepository.findById(messageId).orElse(null);
    }

    /**
     * Deletes a message by ID
     * @param messageId
     * @return number of messages deleted (1 if successful, 0 otherwise)
     */
    public int deleteMessageById(Integer messageId) {
        if (messageRepository.existsById(messageId)) {
            messageRepository.deleteById(messageId);
            return 1;
        }
        return 0;
    }

    /**
     * Updates a message's text
     * @param messageId 
     * @param newMessageText 
     * @return number of messages updated (1 if successful, 0 otherwise)
     */
    public int updateMessage(Integer messageId, String newMessageText) {
        if (newMessageText == null || newMessageText.trim().isEmpty() || newMessageText.length() > 255) {
            return 0;
        }

        Message existingMessage = getMessageById(messageId);
        if (existingMessage == null) {
            return 0;
        }

        existingMessage.setMessageText(newMessageText);
        messageRepository.save(existingMessage);
        return 1;
    }

    /**
     * Gets all messages posted by a specific user
     * @param accountId 
     * @return list of messages
     */
    public List<Message> getMessagesByUser(Integer accountId) {
        return messageRepository.findByPostedBy(accountId);
    }
}