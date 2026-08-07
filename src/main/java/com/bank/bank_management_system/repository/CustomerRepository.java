package com.bank.bank_management_system.repository;
import com.bank.bank_management_system.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> //This repository works with the Customer entity and The primary key (id) type is Long
{

}
