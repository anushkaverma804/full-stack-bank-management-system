package com.bank.bank_management_system.controller;

import com.bank.bank_management_system.dto.response.TransactionHistoryDTO;
import com.bank.bank_management_system.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/{accountId}/transactions")
    public List<TransactionHistoryDTO> getTransactions(
            @PathVariable Long accountId) {

        return transactionService.getTransactions(accountId);
    }
}