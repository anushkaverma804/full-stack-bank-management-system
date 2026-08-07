package com.bank.bank_management_system.dto.request;

import com.bank.bank_management_system.enums.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequestDTO {

    private String name;

    private String email;

    private String password;

    private Role role;

}
