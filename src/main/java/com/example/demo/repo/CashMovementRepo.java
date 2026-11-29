package com.example.demo.repo;

import com.example.demo.model.CashMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CashMovementRepo extends JpaRepository<CashMovement, Integer> {
    Optional<CashMovement> findByOrder_Id(Long id);

    List<CashMovement> findAllByOrder_Id(Long orderId);
}
