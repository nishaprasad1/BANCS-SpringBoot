package com.example.demo.repo;


import com.example.demo.model.Instrument;
import com.example.demo.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepo extends JpaRepository<Order,Long> {

    List<Order> findByStatus(String status);


    List<Order> findByOrdrTypAndStatus(String buy, String placed);

    Optional<Order> findFirstByOrdrTypAndStatusAndInstrumentAndAmtQty(String sell, String placed, Instrument instrument, int amtQty);

    List<Order>
    findByOrdrTypAndStatusAndInstrumentAndAmtQtyAndPriceOrderByIdAsc(
            String ordrTyp,
            String status,
            Instrument instrument,
            int amtQty,
            float price
    );


    Order findByOrderId(String id);
}
