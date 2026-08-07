package com.bank.bank_management_system.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="customer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id // Marks the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;
    private Boolean active = true;

    public Customer(String firstName,String lastName,String email, String phone){
        this.firstName=firstName;
        this.lastName=lastName;
        this.email=email;
        this.phone=phone;

    }
    @OneToMany(mappedBy = "customer")

    @JsonManagedReference

    private List<Account> accounts = new ArrayList<>();
}
