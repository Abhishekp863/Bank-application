package com.demo.bankapp.service;

import com.demo.bankapp.entity.Account;
import com.demo.bankapp.entity.AccountDto;
import com.demo.bankapp.mapper.AccountMapper;
import com.demo.bankapp.repository.AccountRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public Account addAccount(Account account) {
        return accountRepository.save(account);
    }

    @Override
    public Optional<Account> getAccountById(int accountNo) {
        return accountRepository.findById(accountNo);
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public Account deposit(int accountNo, double amount) {
        Optional<Account> optionalAccount = accountRepository.findById(accountNo);
        Account account = optionalAccount.get();
        account.setBalance(account.getBalance() + amount);
        return accountRepository.save(account);
    }

    @Override
    public Account withdraw(int accountNo, double amount) {
        Optional<Account> optionalAccount = accountRepository.findById(accountNo);
        Account account = optionalAccount.get();
        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient Balance");
        }
        account.setBalance(account.getBalance() - amount);
        return accountRepository.save(account);
    }

    @Override
    public void deleteAccount(int accountNo) {
        accountRepository.deleteById(accountNo);
    }
}
