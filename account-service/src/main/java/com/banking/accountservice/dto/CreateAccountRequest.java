package com.banking.accountservice.dto;

import com.banking.accountservice.entity.AccountType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateAccountRequest {

    @NotBlank(message = "Account Holder name is required")
    String accountHolderName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    String email;

    @NotBlank(message = "Email is required")
    String phone;

    @NotBlank(message = "Account Type is required")
    AccountType accountType;

    @NotBlank(message = "Daily transaction limit is required")
    @Positive(message = "Initial deposit must be positive")
    BigDecimal initialDeposit;

}
