package com.harsh.BankingApp.service.impl;

import com.harsh.BankingApp.Dto.AccountDto;
import com.harsh.BankingApp.entity.Account;
import com.harsh.BankingApp.mapper.AccountMapper;
import com.harsh.BankingApp.repository.AccountRepo;
import com.harsh.BankingApp.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepo accountRepo;

    public AccountServiceImpl(AccountRepo accountRepo) {
        this.accountRepo = accountRepo;
    }


    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);
        Account savedAccount = accountRepo.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(Long id) {
        Account account = accountRepo.findById(id).orElseThrow(() -> new RuntimeException("account not exists"));
        return AccountMapper.mapToAccountDto(account);

    }

    @Override
    public AccountDto depositAccount(Long id, double amount) {
        Optional<Account> accountOptional = accountRepo.findById(id);
        Account account = accountOptional.get();
        if (!accountOptional.isEmpty()) {
            account.setBalance(account.getBalance() + amount);
        }
        Account savedAccount = accountRepo.save(account);
        AccountDto data = AccountMapper.mapToAccountDto(savedAccount);
        return data;
    }

    @Override
    public AccountDto withdrawAccount(Long id, double amount) {
        Optional<Account> accountOptional = accountRepo.findById(id);
        Account account = accountOptional.get();
        if (!accountOptional.isEmpty() && account.getBalance() >= amount) {
            account.setBalance(account.getBalance() - amount);
        }
        Account savedAccount = accountRepo.save(account);
        AccountDto data = AccountMapper.mapToAccountDto(savedAccount);
        return data;
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        List<Account> allAccounts = accountRepo.findAll();
        return allAccounts.stream().map((account) -> AccountMapper.mapToAccountDto(account)).collect(Collectors.toList());
    }

    @Override
    public void deleteAccount(long id) {
        Optional<Account> data = accountRepo.findById(id);
        if (!data.isEmpty()) {
            accountRepo.deleteById(id);
        }

    }
}



