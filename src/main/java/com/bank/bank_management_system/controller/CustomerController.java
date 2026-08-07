package com.bank.bank_management_system.controller;

import com.bank.bank_management_system.dto.request.CustomerRequestDTO;
import com.bank.bank_management_system.dto.response.CustomerResponseDTO;
import com.bank.bank_management_system.entity.Customer;
import com.bank.bank_management_system.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    public final CustomerService customerService;

    public CustomerController(CustomerService customerService){
        this.customerService=customerService;
    }
    @PostMapping
    public ResponseEntity<CustomerResponseDTO> createCustomer(
            @Valid @RequestBody CustomerRequestDTO dto) {

        CustomerResponseDTO response = customerService.saveCustomer(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponseDTO>> getAllCustomers() {

        return ResponseEntity.ok(customerService.getAllCustomers());
    }
    @PutMapping("/{id}")
    public Customer updateCustomer(
            @PathVariable Long id,
            @RequestBody Customer customer){

        return customerService.updateCustomer(id, customer);
    }
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<String> deactivateCustomer(
            @PathVariable Long id){

        customerService.deactivateCustomer(id);

        return ResponseEntity.ok("Customer deactivated successfully");
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long id) {

        customerService.deactivateCustomer(id);

        return ResponseEntity.ok("Customer deactivated successfully");
    }
}
