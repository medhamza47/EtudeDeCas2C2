package com.example.client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
@FeignClient(name="voiture-service")
public interface VoitureFeign {
 @GetMapping("/voitures/{id}") VoitureDto get(@PathVariable("id") long id);
}

