package com.example.demo.sheduler;


import com.example.demo.service.MatchingEngineService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderMatchingScheduler {

    private final MatchingEngineService matchingEngineService;

    @Scheduled(fixedDelay = 60000)
    public void runMatchingEngine() {

        matchingEngineService.reconcileOrders();
    }
}