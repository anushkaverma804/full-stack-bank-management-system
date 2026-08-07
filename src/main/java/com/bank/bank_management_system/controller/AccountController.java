package com.bank.bank_management_system.controller;

import com.bank.bank_management_system.dto.request.AccountRequestDTO;
import com.bank.bank_management_system.dto.request.DepositRequestDTO;
import com.bank.bank_management_system.dto.request.TransferRequestDTO;
import com.bank.bank_management_system.dto.request.WithdrawRequestDTO;
import com.bank.bank_management_system.dto.response.AccountResponseDTO;
import com.bank.bank_management_system.dto.response.DepositResponseDTO;
import com.bank.bank_management_system.dto.response.TransferResponseDTO;
import com.bank.bank_management_system.dto.response.WithdrawResponseDTO;
import com.bank.bank_management_system.entity.Account;
import com.bank.bank_management_system.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // Create Account
    @PostMapping
    public ResponseEntity<AccountResponseDTO> createAccount(
            @Valid @RequestBody AccountRequestDTO dto) {

        AccountResponseDTO response = accountService.createAccount(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // Deposit Money
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @PostMapping("/{accountId}/deposit")
    public ResponseEntity<DepositResponseDTO> deposit(
            @PathVariable Long accountId,
            @Valid @RequestBody DepositRequestDTO dto) {

        DepositResponseDTO response = accountService.deposit(accountId, dto);

        return ResponseEntity.ok(response);
    }
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @PostMapping("/{accountId}/withdraw")
    public ResponseEntity<WithdrawResponseDTO> withdraw(
            @PathVariable Long accountId,
            @Valid @RequestBody WithdrawRequestDTO dto) {

        WithdrawResponseDTO response = accountService.withdraw(accountId, dto);

        return ResponseEntity.ok(response);
    }
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @PostMapping("/transfer")
    public ResponseEntity<TransferResponseDTO> transfer(
            @Valid @RequestBody TransferRequestDTO dto){

        TransferResponseDTO response = accountService.transfer(dto);

        return ResponseEntity.ok(response);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(accountService.getAllAccounts());
    }
}