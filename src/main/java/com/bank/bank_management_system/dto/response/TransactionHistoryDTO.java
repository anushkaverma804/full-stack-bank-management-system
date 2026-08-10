package com.bank.bank_management_system.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TransactionHistoryDTO {

    private Long id;
    private String transactionType;
    private Double amount;
    private LocalDateTime transactionDate;
    private Long accountId;
}