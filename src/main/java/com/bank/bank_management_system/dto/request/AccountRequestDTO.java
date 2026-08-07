package com.bank.bank_management_system.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountRequestDTO {

    @NotNull(message = "Customer Id is required")
    private Long customerId;

    @NotBlank(message = "Account Type is required")
    private String accountType;

    @Min(value = 0, message = "Initial balance cannot be negative")
    private Double initialBalance;

}

