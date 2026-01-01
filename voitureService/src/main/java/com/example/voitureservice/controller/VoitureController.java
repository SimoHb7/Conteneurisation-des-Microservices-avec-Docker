package com.example.voitureservice.controller;

import com.example.voitureservice.entity.Voiture;
import com.example.voitureservice.service.VoitureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/voitures")
public class VoitureController {

    @Autowired
    private VoitureService voitureService;

    @GetMapping
    public List<Voiture> findAll() {
        return voitureService.findAll();
    }

    @GetMapping("/{id}")
    public Voiture findById(@PathVariable Long id) throws Exception {
        return voitureService.findById(id);
    }

    @GetMapping("/client/{clientId}")
    public List<Voiture> findByClient(@PathVariable Long clientId) {
        return voitureService.findByClient(clientId);
    }

    @PostMapping
    public Voiture save(@RequestBody Voiture voiture) {
        return voitureService.save(voiture);
    }

}
