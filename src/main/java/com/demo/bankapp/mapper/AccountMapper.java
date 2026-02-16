package com.demo.bankapp.mapper;

import com.demo.bankapp.entity.Account;
import com.demo.bankapp.entity.AccountDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface AccountMapper {

    AccountDto toDTO(Account account);

    Account toEntity(AccountDto accountDto);

    List<AccountDto> toDto(List<Account> accountList);

    List<Account> toEntity(List<AccountDto> accountDtoList);

}
