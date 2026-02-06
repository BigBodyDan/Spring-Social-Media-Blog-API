package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Account;
import com.example.entity.Message;
import com.example.service.AccountService;
import com.example.service.MessageService;

import java.util.List;

@RestController
public class SocialMediaController {
    private final AccountService accountService;
    private final MessageService messageService;

    @Autowired
    public SocialMediaController(AccountService accountService, MessageService messageService) {
        this.accountService = accountService;
        this.messageService = messageService;
    }

    // User Registration
    @PostMapping("/register")
    public ResponseEntity<Account> registerAccount(@RequestBody Account account) {
    
        if (account.getUsername() == null || account.getUsername().isBlank() || account.getPassword() == null || account.getPassword().length() < 4) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Account existingAccount = accountService.findAccountByUsername(account.getUsername());
        if (existingAccount != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        Account registeredAccount = accountService.registerAccount(account);
        return ResponseEntity.ok(registeredAccount);
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<Account> loginAccount(@RequestBody Account account) {
        Account authenticatedAccount = accountService.authenticateAccount(account.getUsername(), account.getPassword());
        if (authenticatedAccount == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(authenticatedAccount);
    }

    // Create New Message
    @PostMapping("/messages")
    public ResponseEntity<Message> createMessage(@RequestBody Message message) {
        if (message.getMessageText() == null || message.getMessageText().isBlank() || message.getMessageText().length() > 255 || message.getPostedBy() == null || 
            !accountService.accountExists(message.getPostedBy())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Message createdMessage = messageService.createMessage(message);
        return ResponseEntity.ok(createdMessage);
    }

    // Get All Messages
    @GetMapping("/messages")
    public ResponseEntity<List<Message>> getAllMessages() {
        List<Message> messages = messageService.getAllMessages();
        return ResponseEntity.ok(messages);
    }

    // Get Message Given Message Id
    @GetMapping("/messages/{message_id}")
    public ResponseEntity<Message> getMessageById(@PathVariable("message_id") Integer messageId) {
        Message message = messageService.getMessageById(messageId);
        if (message == null) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.ok(message);
    }

    // Delete Message Given Message Id
    @DeleteMapping("/messages/{message_id}")
    public ResponseEntity<Integer> deleteMessageById(@PathVariable("message_id") Integer messageId) {
        int rowsDeleted = messageService.deleteMessageById(messageId);
        if (rowsDeleted == 1) {
            return ResponseEntity.ok(rowsDeleted);
        }
        return ResponseEntity.ok().build();
    }

    // Update Message Given Message Id
    @PatchMapping("/messages/{message_id}")
    public ResponseEntity<Integer> updateMessage(@PathVariable("message_id") Integer messageId, @RequestBody Message messageUpdate) {
        
    
        if (messageUpdate.getMessageText() == null || messageUpdate.getMessageText().isBlank() || messageUpdate.getMessageText().length() > 255) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        int rowsUpdated = messageService.updateMessage(messageId, messageUpdate.getMessageText());
        if (rowsUpdated == 1) {
            return ResponseEntity.ok(rowsUpdated);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    // Get All Messages From User Given Account Id
    @GetMapping("/accounts/{account_id}/messages")
    public ResponseEntity<List<Message>> getMessagesByUser(@PathVariable("account_id") Integer accountId) {
        List<Message> messages = messageService.getMessagesByUser(accountId);
        return ResponseEntity.ok(messages);
    }
}