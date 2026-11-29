package com.example.demo.service;


import com.example.demo.model.Customer;
import com.example.demo.model.Instrument;
import com.example.demo.model.Order;
import com.example.demo.model.dto.OrderRequest;
import com.example.demo.model.dto.OrderResponse;
import com.example.demo.repo.CustomerRepo;
import com.example.demo.repo.InstrumentRepository;
import com.example.demo.repo.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class OrderService {

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private InstrumentRepository instrumentRepo;

    @Autowired
    private OrderRepo orderRepo;

    @Transactional(readOnly = true)
    public OrderResponse enterorder(OrderRequest orderRequest) {

        Order order = new Order();
        String orderId = "ORD" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
        order.setOrderId(orderId);

        Customer customer = customerRepo.findById(orderRequest.cust_id())
               .orElseThrow(() -> new RuntimeException("Customer  not found"));
        order.setCustomer(customer);

        Instrument instrument = instrumentRepo.findByIsin(orderRequest.isin());
        order.setInstrument(instrument);

        order.setOrdrTyp(orderRequest.Ordr_typ());
        order.setAmtQty(orderRequest.amt_qty());
        order.setPrice(orderRequest.price());
        order.setOrderValue(orderRequest.price()*orderRequest.amt_qty());
        order.setOrdrDate(LocalDate.now());
        order.setStatus("PLACED");
        orderRepo.save(order);

        OrderResponse orderResponse = new OrderResponse(
                order.getOrderId(),
                order.getCustomer().getCust_id(),
                order.getCustomer().getFirstName(),
                order.getInstrument().getIsin(),
                order.getInstrument().getShrtName(),
                order.getOrdrTyp(),
                order.getAmtQty(),
                order.getPrice(),
                order.getOrderValue(),
                order.getOrdrDate()
        );

        return orderResponse;


    }
}
