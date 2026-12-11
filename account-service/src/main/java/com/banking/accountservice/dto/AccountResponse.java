package com.banking.accountservice.dto;

import com.banking.accountservice.entity.AccountStatus;
import com.banking.accountservice.entity.AccountType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AccountResponse {

    String id;
    String accountNumber;
    String accountHolderName;
    String email;
    String phone;
    AccountStatus accountStatus;
    AccountType accountType;
    BigDecimal balance;
    BigDecimal dailytransactionLimit;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;

}
