package com.example.voiture;
import org.springframework.web.bind.annotation.*;
@RestController public class VoitureController {
 public record Voiture(long id,String marque,String modele) {}
 @GetMapping("/health") public String health(){return "UP";}
 @GetMapping("/voitures/{id}") public Voiture get(@PathVariable long id){return new Voiture(id,"Renault","Clio");}
}

