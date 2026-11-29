package com.example.demo.repo;

import com.example.demo.model.Account;
import com.example.demo.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepo extends JpaRepository<Account, String> {

    Optional<Account> findByIban(String iban);

    Optional<Account> findByCustomer(Customer customer);


}