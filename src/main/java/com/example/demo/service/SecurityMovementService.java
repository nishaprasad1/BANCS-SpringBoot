
package com.example.demo.service;

import com.example.demo.model.Order;
import com.example.demo.model.SecurityMovement;
import com.example.demo.model.dto.SecurityMovementResponse;

import com.example.demo.repo.OrderRepo;
import com.example.demo.repo.SecurityMovementRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class SecurityMovementService {

    @Autowired
    private SecurityMovementRepo securityMovementRepo;

    @Autowired
    private OrderRepo orderRepo;


    @Transactional(readOnly = true)
    public List<SecurityMovementResponse> getAllSecurityMovements() {

        List<SecurityMovement> movements =
                securityMovementRepo.findAll();

        return movements.stream()
                .map(movement -> new SecurityMovementResponse(
                        movement.getSec_Mvmnt_Id(),
                        movement.getOrder().getOrderId(),
                        movement.getCustomer().getCust_id(),
                        movement.getOrder().getInstrument().getInstrmntId(),
                        movement.getOrder().getInstrument().getIsin(),
                        movement.getOrder().getInstrument().getShrtName(),
                        movement.getQuantity(),
                        movement.getCR_DR_FLAG()
                ))
                .toList();
    }

    public List<SecurityMovementResponse> getSecurityMovementsByOrderId(
            String orderId) {

        Order ordr = orderRepo.findByOrderId(orderId);


//        List<SecurityMovement> movements =
//                securityMovementRepo.findAllByOrder_OrderId(ordr.getId());

        Optional<SecurityMovement> movements =
               securityMovementRepo.findByOrder_Id(ordr.getId());

        return movements.stream()
                .map(movement -> new SecurityMovementResponse(
                        movement.getSec_Mvmnt_Id(),
                        movement.getOrder().getOrderId(),
                        movement.getCustomer().getCust_id(),
                        movement.getOrder().getInstrument().getInstrmntId(),
                        movement.getOrder().getInstrument().getIsin(),
                        movement.getOrder().getInstrument().getShrtName(),
                        movement.getQuantity(),
                        movement.getCR_DR_FLAG()
                ))
                .toList();
    }
}
