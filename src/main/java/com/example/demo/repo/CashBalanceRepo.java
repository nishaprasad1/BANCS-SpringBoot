package com.example.demo.repo;


import com.example.demo.model.Account;
import com.example.demo.model.CashBalance;
import com.example.demo.model.CashBalanceId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CashBalanceRepo
        extends JpaRepository<CashBalance, CashBalanceId> {

    Optional<CashBalance>
    findByAccountAndAccountCurrency(
            Account account,
            String accountCurrency);


    List<CashBalance> findAllByAccount(Account account);


}
