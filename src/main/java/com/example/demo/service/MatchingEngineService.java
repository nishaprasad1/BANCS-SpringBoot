package com.example.demo.service;

import com.example.demo.model.Order;
import com.example.demo.processor.ProcessBuySellOrder;
import com.example.demo.repo.OrderRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class MatchingEngineService {

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private ProcessBuySellOrder processBuySellOrder;

    @Transactional
    public void reconcileOrders() {

        List<Order> buyOrders =
                orderRepo.findByOrdrTypAndStatus(
                        "BUY",
                        "PLACED");

        for (Order buy : buyOrders) {

            Optional<Order> sellOpt =
                    orderRepo.findFirstByOrdrTypAndStatusAndInstrumentAndAmtQty(
                            "SELL",
                            "PLACED",
                            buy.getInstrument(),
                            buy.getAmtQty());

            System.out.println(
                    "BUY = "
                            + buy.getInstrument().getInstrmntId()
                            + " Qty = "
                            + buy.getAmtQty());
            System.out.println(
                    "SELL FOUND = " +
                            sellOpt.isPresent());

            if (sellOpt.isPresent()) {

                System.out.println(
                        "MATCH FOUND : "
                                + buy.getOrderId()
                                + " <--> "
                                + sellOpt.get().getOrderId());

                Order sell = sellOpt.get();

                processBuySellOrder.processBuy(buy);


                processBuySellOrder.processSell(sell);

            } else {

                System.out.println(
                        "NO MATCH FOUND FOR BUY ORDER : "
                                + buy.getOrderId());
            }
        }
    }
}