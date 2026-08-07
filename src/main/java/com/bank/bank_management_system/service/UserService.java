package com.bank.bank_management_system.service;

import com.bank.bank_management_system.dto.request.LoginRequestDTO;
import com.bank.bank_management_system.dto.request.RegisterRequestDTO;
import com.bank.bank_management_system.dto.response.LoginResponseDTO;
import com.bank.bank_management_system.entity.User;
import com.bank.bank_management_system.repository.UserRepository;
import com.bank.bank_management_system.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public String register(RegisterRequestDTO dto) {

        if(userRepository.findByEmail(dto.getEmail()).isPresent()){

            throw new RuntimeException("Email already exists");
        }

        User user = new User();

        user.setName(dto.getName());

        user.setEmail(dto.getEmail());

        user.setPassword(
                passwordEncoder.encode(dto.getPassword())
        );

        user.setRole(dto.getRole());

        userRepository.save(user);

        return "User Registered Successfully";
    }
    public LoginResponseDTO login(LoginRequestDTO dto) {

        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid Email"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        String token = jwtService.generateToken(user);

        return new LoginResponseDTO(
                token,
                "Login Successful"
        );
    }

}
