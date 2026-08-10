package com.bank.bank_management_system.service;

import com.bank.bank_management_system.dto.request.AccountRequestDTO;
import com.bank.bank_management_system.dto.request.DepositRequestDTO;
import com.bank.bank_management_system.dto.request.TransferRequestDTO;
import com.bank.bank_management_system.dto.request.WithdrawRequestDTO;
import com.bank.bank_management_system.dto.response.AccountResponseDTO;
import com.bank.bank_management_system.dto.response.DepositResponseDTO;
import com.bank.bank_management_system.dto.response.TransferResponseDTO;
import com.bank.bank_management_system.dto.response.WithdrawResponseDTO;
import com.bank.bank_management_system.entity.Account;
import com.bank.bank_management_system.entity.Customer;
import com.bank.bank_management_system.entity.Transaction;
import com.bank.bank_management_system.enums.TransactionType;
import com.bank.bank_management_system.exception.AccountNotFoundException;
import com.bank.bank_management_system.exception.InsufficientBalanceException;
import com.bank.bank_management_system.repository.AccountRepository;
import com.bank.bank_management_system.repository.CustomerRepository;
import com.bank.bank_management_system.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;

    public AccountService(AccountRepository accountRepository,
                          CustomerRepository customerRepository,
                          TransactionRepository transactionRepository) {

        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
    }

    // CREATE ACCOUNT
    public AccountResponseDTO createAccount(AccountRequestDTO dto) {

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        Account account = new Account();

        account.setAccountNumber("ACC" + System.currentTimeMillis());
        account.setAccountType(dto.getAccountType());
        account.setBalance(dto.getInitialBalance());
        account.setCustomer(customer);

        Account savedAccount = accountRepository.save(account);

        return new AccountResponseDTO(
                savedAccount.getId(),
                savedAccount.getAccountNumber(),
                savedAccount.getAccountType(),
                savedAccount.getBalance(),
                savedAccount.getCustomer().getFirstName()
                        + " "
                        + savedAccount.getCustomer().getLastName()
        );
    }

    // GET ALL ACCOUNTS
    public List<Account> getAllAccounts() {

        return accountRepository.findAll();
    }

    // DEPOSIT
    @Transactional
    public DepositResponseDTO deposit(Long accountId,
                                      DepositRequestDTO dto) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));

        account.setBalance(
                account.getBalance() + dto.getAmount()
        );

        accountRepository.save(account);

        Transaction transaction = new Transaction();

        transaction.setTransactionType(TransactionType.DEPOSIT);
        transaction.setAmount(dto.getAmount());
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setAccount(account);

        transactionRepository.save(transaction);

        return new DepositResponseDTO(
                account.getId(),
                account.getAccountNumber(),
                dto.getAmount(),
                account.getBalance(),
                "Money deposited successfully"
        );
    }

    // WITHDRAW
    @Transactional
    public WithdrawResponseDTO withdraw(Long accountId,
                                        WithdrawRequestDTO dto) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));

        if (account.getBalance() < dto.getAmount()) {

            throw new InsufficientBalanceException(
                    "Insufficient Balance"
            );
        }

        account.setBalance(
                account.getBalance() - dto.getAmount()
        );

        accountRepository.save(account);

        Transaction transaction = new Transaction();

        transaction.setTransactionType(TransactionType.WITHDRAW);
        transaction.setAmount(dto.getAmount());
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setAccount(account);

        transactionRepository.save(transaction);

        return new WithdrawResponseDTO(
                account.getId(),
                account.getAccountNumber(),
                dto.getAmount(),
                account.getBalance(),
                "Money withdrawn successfully"
        );
    }

    // TRANSFER
    @Transactional
    public TransferResponseDTO transfer(TransferRequestDTO dto) {

        Account sender = accountRepository.findById(
                dto.getSenderAccountId()
        ).orElseThrow(() ->
                new AccountNotFoundException(
                        "Sender account not found"
                ));

        Account receiver = accountRepository.findById(
                dto.getReceiverAccountId()
        ).orElseThrow(() ->
                new AccountNotFoundException(
                        "Receiver account not found"
                ));

        // Cannot transfer to same account
        if (sender.getId().equals(receiver.getId())) {

            throw new RuntimeException(
                    "Cannot transfer to the same account"
            );
        }

        // Check balance
        if (sender.getBalance() < dto.getAmount()) {

            throw new InsufficientBalanceException(
                    "Insufficient Balance"
            );
        }

        // Deduct from sender
        sender.setBalance(
                sender.getBalance() - dto.getAmount()
        );

        // Add to receiver
        receiver.setBalance(
                receiver.getBalance() + dto.getAmount()
        );

        accountRepository.save(sender);
        accountRepository.save(receiver);

        // Sender transaction
        Transaction senderTransaction = new Transaction();

        senderTransaction.setTransactionType(
                TransactionType.TRANSFER
        );

        senderTransaction.setAmount(dto.getAmount());
        senderTransaction.setTransactionDate(
                LocalDateTime.now()
        );
        senderTransaction.setAccount(sender);

        transactionRepository.save(senderTransaction);

        // Receiver transaction
        Transaction receiverTransaction = new Transaction();

        receiverTransaction.setTransactionType(
                TransactionType.TRANSFER
        );

        receiverTransaction.setAmount(dto.getAmount());
        receiverTransaction.setTransactionDate(
                LocalDateTime.now()
        );
        receiverTransaction.setAccount(receiver);

        transactionRepository.save(receiverTransaction);

        return new TransferResponseDTO(
                sender.getAccountNumber(),
                receiver.getAccountNumber(),
                dto.getAmount(),
                "Money transferred successfully"
        );
    }
}
