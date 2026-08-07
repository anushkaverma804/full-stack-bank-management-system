package com.bank.bank_management_system.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransferResponseDTO {

    private String senderAccount;

    private String receiverAccount;

    private Double transferredAmount;

    private String message;
}
