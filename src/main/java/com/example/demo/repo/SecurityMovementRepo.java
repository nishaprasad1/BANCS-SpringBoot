package com.example.demo.repo;


import com.example.demo.model.SecurityMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SecurityMovementRepo extends JpaRepository<SecurityMovement, Integer> {
    Optional<SecurityMovement> findByOrder_Id(Long id);

    List<SecurityMovement> findAllByOrder_OrderId(long orderId);
}
