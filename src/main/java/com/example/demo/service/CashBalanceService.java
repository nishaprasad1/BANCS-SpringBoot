
package com.example.demo.service;

import com.example.demo.model.Account;
import com.example.demo.model.Customer;
import com.example.demo.model.CashBalance;

import com.example.demo.model.dto.CashPositionResponse;

import com.example.demo.repo.AccountRepo;
import com.example.demo.repo.CashBalanceRepo;
import com.example.demo.repo.CustomerRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CashBalanceService {

    @Autowired
    private CashBalanceRepo cashBalanceRepo;

    @Autowired
    private AccountRepo accountRepo;

    @Autowired
    private CustomerRepo customerRepo;

    @Transactional(readOnly = true)
    public List<CashPositionResponse> getCustomerCashPosition(
            int customerId) {

        Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        Account account = accountRepo.findByCustomer(customer)
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));

        List<CashBalance> balances =
                cashBalanceRepo.findAllByAccount(account);

        return balances.stream()
                .map(balance -> new CashPositionResponse(
                        customer.getCust_id(),
                        account.getAccountId(),
                        balance.getAccountCurrency(),
                        balance.getAmount()
                ))
                .toList();
    }
}
