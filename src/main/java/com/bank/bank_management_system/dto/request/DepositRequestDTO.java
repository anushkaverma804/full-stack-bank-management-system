package com.bank.bank_management_system.dto.request;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DepositRequestDTO {

    @NotNull(message = "Amount is required")
    @Min(value = 1, message = "Deposit amount must be greater than 0")
    private Double amount;
}
