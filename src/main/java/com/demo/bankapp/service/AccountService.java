package com.demo.bankapp.service;

import com.demo.bankapp.entity.Account;
import com.demo.bankapp.entity.AccountDto;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface AccountService {
    Account addAccount(Account account);

    Optional<Account> getAccountById(int accountNo);

    List<Account> getAllAccounts();

    void deleteAccount(int accountNo);

    Account deposit( int accountNo, double amount);
    Account withdraw( int accountNo, double amount);

}
