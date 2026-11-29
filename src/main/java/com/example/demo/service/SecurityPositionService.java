
package com.example.demo.service;

import com.example.demo.model.Customer;
import com.example.demo.model.SecurityPosition;

import com.example.demo.model.dto.SecurityPositionResponse;

import com.example.demo.repo.CustomerRepo;
import com.example.demo.repo.SecurityPositionRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SecurityPositionService {

    @Autowired
    private SecurityPositionRepo securityPositionRepo;

    @Autowired
    private CustomerRepo customerRepo;

    @Transactional(readOnly = true)
    public List<SecurityPositionResponse> getCustomerSecurityPosition(
            int customerId) {

        Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        List<SecurityPosition> positions =
                securityPositionRepo.findAllByCustomer(customer);

        return positions.stream()
                .map(position -> new SecurityPositionResponse(
                        customer.getCust_id(),
                        position.getInstrument().getInstrmntId(),
                        position.getInstrument().getIsin(),
                        position.getInstrument().getShrtName(),
                        position.getQTY()
                ))
                .toList();
    }
}
