package com.example.demo.controller;


import com.example.demo.model.Instrument;
import com.example.demo.service.InstrumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instrument")
@CrossOrigin
public class InstrumentController {

    @Autowired
    private InstrumentService service;

    // 1. Create Instrument
    @PostMapping("/create")
    public Instrument createInstrument(
            @RequestBody Instrument instrument) {

        return service.createInstrument(instrument);
    }

    // 2. Modify Instrument
    @PutMapping("/modify")
    public Instrument modifyInstrument(
            @RequestBody Instrument instrument) {

        return service.modifyInstrument(instrument);
    }

    // 3. Search Instrument by Short Name
    @GetMapping("/search")
    public List<Instrument> searchInstrument(
            @RequestParam String shrtName) {

        return service.searchInstrument(shrtName);
    }

    // 4. Show All Instruments
    @GetMapping("/all")
    public List<Instrument> getAllInstruments() {
        return service.getAllInstruments();
    }

}
