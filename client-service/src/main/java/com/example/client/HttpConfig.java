package com.example.client;
import org.springframework.context.annotation.*;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
@Configuration public class HttpConfig {
 @Bean @LoadBalanced RestTemplate restTemplate(){return new RestTemplate();}
 @Bean @LoadBalanced WebClient.Builder webClient(){return WebClient.builder();}
}

