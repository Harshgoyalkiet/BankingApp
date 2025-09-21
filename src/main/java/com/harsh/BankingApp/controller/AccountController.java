package com.harsh.BankingApp.controller;

import com.harsh.BankingApp.Dto.AccountDto;
import com.harsh.BankingApp.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    public void setAccountService(AccountService accountService) {
        this.accountService = accountService;
    }


    @PostMapping("/addAccount")
    public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto) {
        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
    }

    @GetMapping("/getAccount/{id}")
    public ResponseEntity<AccountDto> getAccount(@PathVariable Long id) {
        AccountDto accountDto = accountService.getAccountById(id);
        return ResponseEntity.ok(accountDto);
    }

    @PutMapping("/deposit/{id}")
    public ResponseEntity<AccountDto> depositAccount(@PathVariable long id, @RequestBody AccountDto accountDto) {
        AccountDto accountDto1 = accountService.depositAccount(id, accountDto.getBalance());
        return ResponseEntity.ok(accountDto1);
    }

    @PutMapping("/withdraw/{id}")
    public ResponseEntity<AccountDto> withdrawAccount(@PathVariable Long id, @RequestBody AccountDto accountDto) {
        AccountDto accountDto1 = accountService.withdrawAccount(id, accountDto.getBalance());
        return ResponseEntity.ok(accountDto1);
    }

    @GetMapping("/getAllAccounts")
    public ResponseEntity<List<AccountDto>> getAllAccounts() {
        List<AccountDto> allAccounts = accountService.getAllAccounts();
        return ResponseEntity.ok(allAccounts);
    }

    @DeleteMapping("/deleteAccount/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id) {
        accountService.deleteAccount(id);
        return ResponseEntity.ok("Account is deleted successfully");
    }


}



