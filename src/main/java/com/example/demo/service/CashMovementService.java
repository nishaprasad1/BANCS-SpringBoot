
package com.example.demo.service;

import com.example.demo.model.CashMovement;
import com.example.demo.model.Order;
import com.example.demo.model.dto.CashMovementResponse;

import com.example.demo.repo.CashMovementRepo;

import com.example.demo.repo.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CashMovementService {

    @Autowired
    private CashMovementRepo cashMovementRepo;

    @Autowired
    private OrderRepo  orderRepo;

    @Transactional(readOnly = true)
    public List<CashMovementResponse> getAllCashMovements() {

        List<CashMovement> movements =
                cashMovementRepo.findAll();

        return movements.stream()
                .map(movement -> new CashMovementResponse(
                        movement.getCash_Mvmnt_Id(),
                        movement.getOrder().getOrderId(),
                        movement.getCustomer().getCust_id(),
                        movement.getAmount(),
                        movement.getCR_DR_FLAG()
                ))
                .toList();
    }

    public List<CashMovementResponse> getCashMovementsByOrderId(
            String orderId) {

        Order ordr =new Order();
        ordr=orderRepo.findByOrderId(orderId);

        List<CashMovement> movements =
                cashMovementRepo.findAllByOrder_Id(ordr.getId());

        return movements.stream()
                .map(movement -> new CashMovementResponse(
                        movement.getCash_Mvmnt_Id(),
                        movement.getOrder().getOrderId(),
                        movement.getCustomer().getCust_id(),
                        movement.getAmount(),
                        movement.getCR_DR_FLAG()
                ))
                .toList();
    }
}
