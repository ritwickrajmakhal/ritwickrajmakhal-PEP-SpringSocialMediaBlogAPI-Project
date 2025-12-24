package com.example.service;

import com.example.entity.Account;
import com.example.exception.BadRequestException;
import com.example.exception.DuplicateUsernameException;
import com.example.exception.Unauthorized;
import com.example.repository.AccountRepository;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    private AccountRepository accountRepository;
    @Autowired
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account register(Account account) {
        final String userName = account.getUsername();
        final String password = account.getPassword();

        if(userName == null || userName.isBlank()) {
            throw new BadRequestException("Username must not be blank");
        }
        if(password == null || password.length() < 4) {
            throw new BadRequestException("Password must be at least 4 characters");
        }
        Optional<Account> existingAccount = accountRepository.findByUsername(userName);
        if(existingAccount.isPresent()) {
            throw new DuplicateUsernameException(userName);
        }
        return accountRepository.save(account);
    }

    public Account login(Account account) {
        Optional<Account> optionalAccount = accountRepository.findByUsername(account.getUsername());
        if(optionalAccount.isPresent()) {
            Account existingAccount = optionalAccount.get();
            if(existingAccount.getPassword().equals(account.getPassword())) {
                return existingAccount;
            }
        }
        throw new Unauthorized("Invalid Credentials");
    }
}
