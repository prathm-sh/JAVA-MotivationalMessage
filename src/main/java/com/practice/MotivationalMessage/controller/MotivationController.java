package com.practice.MotivationalMessage.controller;

import com.practice.MotivationalMessage.service.MotivationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import java.util.*;

@RestController
public class MotivationController {
    private MotivationService motivationService;

    public MotivationController(MotivationService motivationService){
        this.motivationService = motivationService;
    }

    @GetMapping("/gm")
    public Mono<Map<String,String>> gm(@RequestParam String currency,
                                       @RequestParam double amount){
        return motivationService.gm(currency,amount);
    }
}
