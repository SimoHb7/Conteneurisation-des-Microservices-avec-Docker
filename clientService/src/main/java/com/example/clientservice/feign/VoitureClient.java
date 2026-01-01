package com.example.clientservice.feign;

import com.example.clientservice.model.Voiture;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "service-voiture")
public interface VoitureClient {

    @GetMapping("/voitures/client/{id}")
    List<Voiture> findByClient(@PathVariable Long id);

}
