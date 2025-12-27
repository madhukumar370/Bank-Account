package com.bank.account.service;

import java.util.List;
import com.bank.account.dto.*;

public interface AccountService {

    AccountResponse createAccount(CreateAccountRequest request);

    AccountResponse getAccountByNumber(String accountNumber);

    List<AccountResponse> getAccountsByUser(Long userId);
}

