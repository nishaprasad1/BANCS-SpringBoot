package com.example.demo.service;


import com.example.demo.model.Account;
import com.example.demo.model.CashBalance;
import com.example.demo.model.Customer;
import com.example.demo.model.dto.CustomerRequest;
import com.example.demo.model.dto.CustomerResponse;
import com.example.demo.repo.AccountRepo;
import com.example.demo.repo.CashBalanceRepo;
import com.example.demo.repo.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CustomerService {

    @Autowired
    CustomerRepo customerRepo;

    @Autowired
    private AccountRepo accountRepo;

    @Autowired
    CashBalanceRepo cashBalanceRepo;

    public List<Customer> findAllCustomers() {
        return customerRepo.findAll();
    }

//    public void createCustomerServ(Customer customer) {
//        customerRepo.save(customer);
//    }

    @Transactional
    public void createCustomerServ(
            CustomerRequest request) {

        Customer customer =
                new Customer();

        customer.setFirstName(
                request.firstName()
        );

        customer.setLastName(
                request.lastName()
        );

        customer.setEmail(
                request.email()
        );

        customer.setStatus("ACTIVE");

        Customer savedCustomer =
                customerRepo.save(customer);

        Account account =
                new Account();

        account.setAccountId(
                "ACC-" +
                        UUID.randomUUID()
                                .toString()
                                .substring(0,8)
                                .toUpperCase()
        );

        account.setIban(
                "NL" +
                        UUID.randomUUID()
                                .toString()
                                .replace("-","")
                                .substring(0,16)
                                .toUpperCase()
        );

        account.setAccountCurrency(
                request.accountCurrency()
        );

        account.setAccountType(
                request.accountType()
        );

        account.setAccountStatus(
                "ACTIVE"
        );

        account.setCustomer(
                savedCustomer
        );

        accountRepo.save(account);


        CashBalance cashBalance =
                new CashBalance();
        cashBalance.setAccount(account);
        cashBalance.setAccountCurrency(account.getAccountCurrency());
        cashBalance.setAmount(BigDecimal.valueOf(500000));
        cashBalanceRepo.save(cashBalance);

    }


    public CustomerResponse findACustomers(int id) {

        Customer customer =
                customerRepo.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Customer not found"
                                ));

        Optional<Account> accountOpt =
                accountRepo.findByCustomer(customer);
        String iban = null;
        String accountType = null;
        String accountCurrency = null;

        if (accountOpt.isPresent()) {

            Account account = accountOpt.get();

            iban = account.getIban();
            accountType = account.getAccountType();
            accountCurrency = account.getAccountCurrency();
        }

        return new CustomerResponse(
                customer.getCust_id(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getStatus(),
                iban,
                accountType,
                accountCurrency
        );
    }
    public void modifyCustomerServ(Customer customer) {
        Customer cust = customerRepo.findById(customer.getCust_id()).orElseThrow();
        if(customer.getStatus() != null  && customer.getStatus() != ""   ) {
            cust.setStatus(customer.getStatus());
        }

        if(customer.getEmail() != null   && customer.getEmail() != ""   )    {
            cust.setEmail(customer.getEmail());
        }

        if(customer.getFirstName() != null    && customer.getFirstName() != ""  ) {
            cust.setFirstName(customer.getFirstName());
        }

        if(customer.getLastName() != null   && customer.getLastName() != ""  ) {
            cust.setLastName(customer.getLastName());
        }
        customerRepo.save(cust);



    }

    public List<Customer> findByStatus(String active) {
        return customerRepo.findByStatus(active);
    }


    public void removeCustomer(Integer custId){

        Customer customer =
                customerRepo.findById(custId)
                        .orElseThrow();

        customer.setStatus("INACTIVE");

        customerRepo.save(customer);

    }




}
