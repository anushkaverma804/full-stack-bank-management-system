package com.bank.bank_management_system.dto.response;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DepositResponseDTO {

    private Long accountId;

    private String accountNumber;

    private Double depositedAmount;

    private Double currentBalance;

    private String message;
}
