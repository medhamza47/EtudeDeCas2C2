package com.example.client;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
@RestController public class ClientController {
 private final RestTemplate rest;
 private final WebClient web;
 private final VoitureFeign feign;
 public ClientController(RestTemplate rest,WebClient.Builder web,VoitureFeign feign){this.rest=rest;this.web=web.build();this.feign=feign;}
 @GetMapping("/health") public String health(){return "UP";}
 @GetMapping("/clients/rest/{id}") public VoitureDto rest(@PathVariable long id){return rest.getForObject("http://voiture-service/voitures/{id}",VoitureDto.class,id);}
 @GetMapping("/clients/feign/{id}") public VoitureDto feign(@PathVariable long id){return feign.get(id);}
 @GetMapping("/clients/web/{id}") public VoitureDto web(@PathVariable long id){return web.get().uri("http://voiture-service/voitures/{id}",id).retrieve().bodyToMono(VoitureDto.class).block();}
}
record VoitureDto(long id,String marque,String modele) {}

