package com.bank.account.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.bank.account.dto.*;
import com.bank.account.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public AccountResponse createAccount(@RequestBody CreateAccountRequest request) {
        return service.createAccount(request);
    }

    @GetMapping("/{accountNumber}")
    public AccountResponse getByAccountNumber(@PathVariable String accountNumber) {
        return service.getAccountByNumber(accountNumber);
    }

    @GetMapping("/user/{userId}")
    public List<AccountResponse> getByUser(@PathVariable Long userId) {
        return service.getAccountsByUser(userId);
    }
}

