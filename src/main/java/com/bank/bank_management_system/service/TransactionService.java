package com.bank.bank_management_system.service;

import com.bank.bank_management_system.dto.response.TransactionHistoryDTO;
import com.bank.bank_management_system.entity.Transaction;
import com.bank.bank_management_system.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<TransactionHistoryDTO> getTransactions(Long accountId) {

        List<Transaction> transactions =
                transactionRepository.findByAccountId(accountId);

        return transactions.stream()
                .map(transaction -> new TransactionHistoryDTO(
                        transaction.getId(),
                        transaction.getTransactionType().name(),
                        transaction.getAmount(),
                        transaction.getTransactionDate(),
                        transaction.getAccount().getId()
                ))
                .toList();
    }
}
