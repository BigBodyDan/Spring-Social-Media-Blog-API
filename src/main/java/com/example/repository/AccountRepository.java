package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, Integer>{
    /**
     * Finds an account by username
     * @param username
     * @return the Account if found, null otherwise
     */
    Account findAccountByUsername(String username);

    /**
     * Checks if an account exists with the given username
     * @param username
     * @return true if an account exists with this username, false otherwise
     */
    boolean existsByUsername(String username);
}