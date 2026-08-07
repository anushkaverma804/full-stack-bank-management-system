package com.bank.bank_management_system.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransactionHistoryDTO {

    private Long transactionId;
    private String transactionType;
    private Double amount;
    private LocalDateTime transactionDate;
    private String accountNumber;
}
