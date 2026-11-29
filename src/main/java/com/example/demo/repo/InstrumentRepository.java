package com.example.demo.repo;

import com.example.demo.model.Instrument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InstrumentRepository extends JpaRepository<Instrument, Integer> {
    List<Instrument> findByShrtNameContainingIgnoreCase(String shrtName);

    Instrument findByIsin(String isin);
}
