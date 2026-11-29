package com.example.demo.processor;

import com.example.demo.model.*;
import com.example.demo.repo.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@Transactional
public class ProcessBuySellOrder {

    @Autowired
    private CashBalanceRepo cashBalanceRepo;

    @Autowired
    private SecurityPositionRepo securityPositionRepo;

    @Autowired
    private AccountRepo accountRepo;

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private CashMovementRepo cashMovementRepo;

    @Autowired
    private SecurityMovementRepo securityMovementRepo;

    public void processBuy(Order order) {
        System.out.println(
                "Customer Id = "
                        + order.getCustomer().getCust_id());

        Account account =
                accountRepo
                        .findByCustomer(order.getCustomer())
                        .orElse(null);


        if(account == null) {

            System.out.println(
                    "Account not found for customer "
                            + order.getCustomer().getCust_id());

            order.setStatus("REJECTED");

            orderRepo.save(order);

            return;
        }
        CashBalance cashBalance =
                cashBalanceRepo
                        .findByAccountAndAccountCurrency(
                                account,
                                "EUR")
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Balance not found"));

        BigDecimal tradeAmount =
                BigDecimal.valueOf(order.getAmtQty())
                        .multiply(
                                BigDecimal.valueOf(
                                        order.getPrice()));

        cashBalance.setAmount(
                cashBalance.getAmount()
                        .subtract(tradeAmount));

        cashBalanceRepo.save(cashBalance);

        Optional<SecurityPosition> positionOpt =
                securityPositionRepo
                        .findByCustomerAndInstrument(
                                order.getCustomer(),
                                order.getInstrument());

        if(positionOpt.isPresent()) {

            SecurityPosition position =
                    positionOpt.get();

            position.setQTY(
                    position.getQTY()
                            .add(
                                    BigDecimal.valueOf(
                                            order.getAmtQty())));

            securityPositionRepo.save(position);

        } else {

            SecurityPosition position =
                    SecurityPosition.builder()
                            .customer(order.getCustomer())
                            .instrument(order.getInstrument())
                            .QTY(
                                    BigDecimal.valueOf(
                                            order.getAmtQty()))
                            .build();

            securityPositionRepo.save(position);
        }

        order.setStatus("EXECUTED");
        orderRepo.save(order);

        //Writing Cash Movement starts

        Optional<CashMovement> existing =
                cashMovementRepo.findByOrder_Id(order.getId());

        if (existing.isEmpty()) {

            CashMovement cashMovement = new CashMovement();
            cashMovement.setCR_DR_FLAG("DEBIT");
            cashMovement.setAmount(tradeAmount);
            cashMovement.setOrder(order);
            cashMovement.setCustomer(order.getCustomer());
            cashMovementRepo.save(cashMovement);
        }

        //Writing Cash Movement ENDS

        //Writing Secu Movement starts

        Optional<SecurityMovement> existing_s =
                securityMovementRepo.findByOrder_Id(order.getId());

        if (existing_s.isEmpty()) {
            SecurityMovement securityMovement = new SecurityMovement();
            securityMovement.setCR_DR_FLAG("CREDIT");
            securityMovement.setQuantity(BigDecimal.valueOf(order.getAmtQty()));
            securityMovement.setCustomer(order.getCustomer());
            securityMovement.setOrder(order);
            securityMovementRepo.save(securityMovement);

        }
        //Writing Secu Movement ENDS



    }


    public void processSell(Order order) {
        System.out.println(
                "Customer Id = "
                        + order.getCustomer().getCust_id());

        Account account =
                accountRepo
                        .findByCustomer(order.getCustomer())
                        .orElse(null);


        if(account == null) {

            System.out.println(
                    "Account not found for customer "
                            + order.getCustomer().getCust_id());

            order.setStatus("REJECTED");

            orderRepo.save(order);

            return;
        }
        CashBalance cashBalance =
                cashBalanceRepo
                        .findByAccountAndAccountCurrency(
                                account,
                                "EUR")
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Balance not found"));

        BigDecimal tradeAmount =
                BigDecimal.valueOf(order.getAmtQty())
                        .multiply(
                                BigDecimal.valueOf(
                                        order.getPrice()));

        cashBalance.setAmount(
                cashBalance.getAmount()
                        .add(tradeAmount));

        cashBalanceRepo.save(cashBalance);

        Optional<SecurityPosition> positionOpt =
                securityPositionRepo
                        .findByCustomerAndInstrument(
                                order.getCustomer(),
                                order.getInstrument());

        if(positionOpt.isPresent()) {

            SecurityPosition position =
                    positionOpt.get();

            position.setQTY(
                    position.getQTY()
                            .subtract(
                                    BigDecimal.valueOf(
                                            order.getAmtQty())));

            securityPositionRepo.save(position);

        } else {

            SecurityPosition position =
                    SecurityPosition.builder()
                            .customer(order.getCustomer())
                            .instrument(order.getInstrument())
                            .QTY(
                                    BigDecimal.valueOf(
                                            order.getAmtQty()))
                            .build();

            securityPositionRepo.save(position);
        }

        order.setStatus("EXECUTED");
        orderRepo.save(order);


        //Writing Cash Movement starts

        Optional<CashMovement> existing =
                cashMovementRepo.findByOrder_Id(order.getId());

        if (existing.isEmpty()) {

            CashMovement cashMovement = new CashMovement();
            cashMovement.setCR_DR_FLAG("CREDIT");
            cashMovement.setAmount(tradeAmount);
            cashMovement.setOrder(order);
            cashMovement.setCustomer(order.getCustomer());
            cashMovementRepo.save(cashMovement);
        }

        //Writing Cash Movement ENDS

        //Writing Secu Movement starts

        Optional<SecurityMovement> existing_s =
                securityMovementRepo.findByOrder_Id(order.getId());

        if (existing_s.isEmpty()) {
            SecurityMovement securityMovement = new SecurityMovement();
            securityMovement.setCR_DR_FLAG("DEBIT");
            securityMovement.setQuantity(BigDecimal.valueOf(order.getAmtQty()));
            securityMovement.setCustomer(order.getCustomer());
            securityMovement.setOrder(order);
            securityMovementRepo.save(securityMovement);

        }
        //Writing Secu Movement ENDS





    }



}