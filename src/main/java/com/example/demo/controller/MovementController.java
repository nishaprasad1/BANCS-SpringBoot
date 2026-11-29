
package com.example.demo.controller;

import com.example.demo.model.dto.CashMovementResponse;
import com.example.demo.model.dto.SecurityMovementResponse;

import com.example.demo.service.CashMovementService;
import com.example.demo.service.SecurityMovementService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/movements")
@CrossOrigin(origins = "http://localhost:5173")
public class MovementController {

    @Autowired
    private CashMovementService cashMovementService;

    @Autowired
    private SecurityMovementService securityMovementService;

    @GetMapping("/cash")
    public ResponseEntity<List<CashMovementResponse>>
    getAllCashMovements() {

        List<CashMovementResponse> response =
                cashMovementService.getAllCashMovements();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/security")
    public ResponseEntity<List<SecurityMovementResponse>>
    getAllSecurityMovements() {

        List<SecurityMovementResponse> response =
                securityMovementService.getAllSecurityMovements();

        return ResponseEntity.ok(response);
    }

    @Transactional(readOnly = true)
    @GetMapping("/order/{orderId}/cash")
    public ResponseEntity<List<CashMovementResponse>>
    getCashMovementsByOrderId(
            @PathVariable String orderId) {

        List<CashMovementResponse> response =
                cashMovementService.getCashMovementsByOrderId(orderId);

        return ResponseEntity.ok(response);
    }


    @GetMapping("/order/{orderId}/security")
    public ResponseEntity<List<SecurityMovementResponse>>
    getSecurityMovementsByOrderId(
            @PathVariable String orderId) {

        List<SecurityMovementResponse> response =
                securityMovementService.getSecurityMovementsByOrderId(orderId);

        return ResponseEntity.ok(response);
    }
}
