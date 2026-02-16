package com.demo.bankapp.controller;

import com.demo.bankapp.entity.Account;
import com.demo.bankapp.entity.AccountDto;
import com.demo.bankapp.repository.AccountRepository;
import com.demo.bankapp.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/account")
@AllArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/add")
    public ResponseEntity<Account> addAccount(@RequestBody Account account) {
        return new ResponseEntity<>(accountService.addAccount(account), HttpStatus.CREATED);
    }

    @GetMapping("/get/{accountNo}")
    public ResponseEntity<Optional<Account>> getAccountById(@PathVariable int accountNo) {
        return new ResponseEntity<>(accountService.getAccountById(accountNo), HttpStatus.OK);
    }

    @GetMapping("/get/all")
    public ResponseEntity<List<Account>> getAllAccounts() {
        return new ResponseEntity<>(accountService.getAllAccounts(), HttpStatus.OK);
    }

    @PutMapping("/deposit")
    public ResponseEntity<Account> deposit(@RequestBody Map<String, String> request) {
        Integer accountNo = Integer.valueOf(request.get("accountNo"));
        Double amount = Double.valueOf(request.get("amount"));
        return new ResponseEntity<>(accountService.deposit(accountNo, amount), HttpStatus.ACCEPTED);
    }

    @PutMapping("/withdraw")
    public ResponseEntity<Account> withdraw(@RequestBody Map<String, String> request) {
        Integer accountNo = Integer.valueOf(request.get("accountNo"));
        Double amount = Double.valueOf(request.get("amount"));
        return new ResponseEntity<>(accountService.withdraw(accountNo, amount), HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/delete/{accountNo}")
    public ResponseEntity<String> deleteAccount(@PathVariable int accountNo) {
        accountService.deleteAccount(accountNo);
        return new ResponseEntity<>("Account Deleted", HttpStatus.OK);
    }
}
