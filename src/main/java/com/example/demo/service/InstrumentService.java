package com.example.demo.service;


import com.example.demo.model.Instrument;
import com.example.demo.repo.InstrumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstrumentService {

    @Autowired
    private InstrumentRepository repository;

    // Create Instrument
    public Instrument createInstrument(Instrument instrument) {
        return repository.save(instrument);
    }

    // Modify Instrument
    public Instrument modifyInstrument(Instrument updatedInstrument) {

        Instrument instrument =
                repository.findById(updatedInstrument.getInstrmntId())
                        .orElseThrow(() ->
                                new RuntimeException("Instrument not found"));

        instrument.setIsin(updatedInstrument.getIsin());
        instrument.setShrtName(updatedInstrument.getShrtName());
        instrument.setCurrency(updatedInstrument.getCurrency());

        return repository.save(instrument);
    }

    // Search by Short Name
    public List<Instrument> searchInstrument(String shrtName) {
        return repository.findByShrtNameContainingIgnoreCase(shrtName);
    }

    // Show All Instruments
    public List<Instrument> getAllInstruments() {
        return repository.findAll();
    }

//    public Instrument getInstrumentByISIN(String isin) {
//
//        return repository.findByISIN(isin);
//    }

}
