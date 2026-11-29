
package com.example.demo.controller;

import com.example.demo.model.dto.CashPositionResponse;
import com.example.demo.model.dto.SecurityPositionResponse;

import com.example.demo.service.CashBalanceService;
import com.example.demo.service.SecurityPositionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/positions/customer/{id}")
public class PositionController {

    @Autowired
    private CashBalanceService cashBalanceService;

    @Autowired
    private SecurityPositionService securityPositionService;

    @GetMapping("/cash")
    public ResponseEntity<List<CashPositionResponse>>
    getCashPosition(@PathVariable int id) {

        List<CashPositionResponse> response =
                cashBalanceService.getCustomerCashPosition(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/security")
    public ResponseEntity<List<SecurityPositionResponse>>
    getSecurityPosition(@PathVariable int id) {

        List<SecurityPositionResponse> response =
                securityPositionService.getCustomerSecurityPosition(id);

        return ResponseEntity.ok(response);
    }
}
