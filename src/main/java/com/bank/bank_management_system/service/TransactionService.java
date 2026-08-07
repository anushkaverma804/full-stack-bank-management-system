package com.bank.bank_management_system.service;
import com.bank.bank_management_system.dto.response.TransactionHistoryDTO;
import com.bank.bank_management_system.entity.Transaction;
import com.bank.bank_management_system.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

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
                        transaction.getTransactionType(),
                        transaction.getAmount(),
                        transaction.getTransactionDate(),
                        transaction.getAccount().getAccountNumber()
                ))
                .collect(Collectors.toList());
    }
}
