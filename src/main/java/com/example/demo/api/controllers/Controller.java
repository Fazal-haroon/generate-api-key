package com.example.demo.api.controllers;

import com.example.demo.api.services.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/2.0/keys")
public class Controller {

    @Autowired
    private Service service;

    @PostMapping("/apikeygenerate")
    public ResponseEntity<String> generateApiKey(@RequestParam String companyName) {
        String apiKey = service.createApiKey(companyName);
        return ResponseEntity.ok("Your API key: " + apiKey);
    }


}