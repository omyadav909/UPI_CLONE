package com.example.payment_routing_engine.controller;

import com.example.payment_routing_engine.entity.Transaction;
import com.example.payment_routing_engine.service.RoutingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/route")
public class RoutingController {

    private final RoutingService service;

    public RoutingController(RoutingService service) {
        this.service = service;
    }

    @PostMapping
    public Transaction routePayment(@RequestParam Double amount) {
        return service.process(amount);
    }
}
