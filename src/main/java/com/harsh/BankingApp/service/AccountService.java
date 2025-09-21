package com.harsh.BankingApp.service;

import com.harsh.BankingApp.Dto.AccountDto;

import java.util.List;

public interface AccountService {
    AccountDto createAccount(AccountDto account);

    AccountDto getAccountById(Long id);

    AccountDto depositAccount(Long id, double amount);

    AccountDto withdrawAccount(Long id, double amount);

    List<AccountDto> getAllAccounts();

    void deleteAccount(long id);


}
