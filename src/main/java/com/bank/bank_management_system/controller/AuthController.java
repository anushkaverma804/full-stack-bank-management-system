package com.bank.bank_management_system.controller;

import com.bank.bank_management_system.dto.request.LoginRequestDTO;
import com.bank.bank_management_system.dto.request.RegisterRequestDTO;
import com.bank.bank_management_system.dto.response.LoginResponseDTO;
import com.bank.bank_management_system.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService){

        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody RegisterRequestDTO dto){

        return ResponseEntity.ok(
                userService.register(dto)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @RequestBody LoginRequestDTO dto) {

        return ResponseEntity.ok(
                userService.login(dto)
        );
    }

}
