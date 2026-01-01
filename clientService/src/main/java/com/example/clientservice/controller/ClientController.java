package com.example.clientservice.controller;

import com.example.clientservice.entity.Client;
import com.example.clientservice.model.Voiture;
import com.example.clientservice.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @GetMapping
    public List<Client> findAll() {
        return clientService.findAll();
    }

    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id) throws Exception {
        return clientService.findById(id);
    }

    @PostMapping
    public Client save(@RequestBody Client client) {
        return clientService.save(client);
    }

    @GetMapping("/{id}/voitures")
    public List<Voiture> findVoitures(@PathVariable Long id) {
        return clientService.findVoituresByClient(id);
    }

}
