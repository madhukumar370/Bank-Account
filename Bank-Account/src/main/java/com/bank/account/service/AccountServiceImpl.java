package com.bank.account.service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bank.account.dto.*;
import com.bank.account.entity.Account;
import com.bank.account.exception.AccountNotFoundException;
import com.bank.account.repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repository;

    public AccountServiceImpl(AccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public AccountResponse createAccount(CreateAccountRequest request) {

        Account account = new Account();
        account.setUserId(request.userId);
        account.setAccountType(request.accountType);
        account.setBalance(request.initialBalance);
        account.setAccountNumber(UUID.randomUUID().toString());

        repository.save(account);
        return mapToResponse(account);
    }

    @Override
    public AccountResponse getAccountByNumber(String accountNumber) {
        Account account = repository.findByAccountNumber(accountNumber);
        if (account == null) {
            throw new AccountNotFoundException("Account not found");
        }
        return mapToResponse(account);
    }

    @Override
    public List<AccountResponse> getAccountsByUser(Long userId) {
        return repository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private AccountResponse mapToResponse(Account account) {
        AccountResponse response = new AccountResponse();
        response.id = account.getId();
        response.accountNumber = account.getAccountNumber();
        response.accountType = account.getAccountType();
        response.balance = account.getBalance();
        return response;
    }
}

