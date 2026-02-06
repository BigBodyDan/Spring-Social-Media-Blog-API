package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Account;
import com.example.repository.AccountRepository;

@Service
public class AccountService {
    private final AccountRepository accountRepository;

    @Autowired
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    /**
     * Registers a new account
     * @param account 
     * @return the registered account, or null if registration failed
     */
    public Account registerAccount(Account account) {
        if (accountRepository.existsByUsername(account.getUsername())) {
            return null;
        }
        
        return accountRepository.save(account);
    }

    /**
     * Authenticates an account by username and password
     * @param username 
     * @param password
     * @return the authenticated account if successful, null otherwise
     */
    public Account authenticateAccount(String username, String password) {
        Account account = accountRepository.findAccountByUsername(username);
        if (account != null && account.getPassword().equals(password)) {
            return account;
        }
        return null;
    }

    /**
     * Finds an account by username
     * @param username
     * @return the account if found, null otherwise
     */
    public Account findAccountByUsername(String username) {
        return accountRepository.findAccountByUsername(username);
    }

    /**
     * Checks if an account exists with the given ID
     * @param accountId
     * @return true if account exists, false otherwise
     */
    public boolean accountExists(Integer accountId) {
        return accountRepository.existsById(accountId);
    }

    /**
     * Gets an account by ID
     * @param accountId
     * @return the account if found, null otherwise
     */
    public Account getAccountById(Integer accountId) {
        return accountRepository.findById(accountId).orElse(null);
    }
}