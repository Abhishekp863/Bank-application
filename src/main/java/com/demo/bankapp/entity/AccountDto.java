package com.demo.bankapp.entity;

import jakarta.persistence.*;
import lombok.Data;

public record AccountDto(
        Integer accountNo,
        String accountName,
        Double balance)
{ }
