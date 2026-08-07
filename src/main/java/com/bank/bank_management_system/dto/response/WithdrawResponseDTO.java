package com.bank.bank_management_system.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WithdrawResponseDTO {

    private Long accountId;

    private String accountNumber;

    private Double withdrawnAmount;

    private Double currentBalance;

    private String message;
}
