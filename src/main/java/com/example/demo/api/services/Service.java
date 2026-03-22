package com.example.demo.api.services;

import com.example.demo.api.models.ApiKey;
import com.example.demo.api.repo.ApiKeyRepo;
import com.example.demo.api.utils.ApiKeyUtil;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;

@org.springframework.stereotype.Service
public class Service {

    @Autowired
    private ApiKeyRepo apiKeyRepo;

    public String createApiKey(String companyName) {
        String rawKey = ApiKeyUtil.generateApiKey();
        String hashApiKey = ApiKeyUtil.hashApiKey(rawKey);

        ApiKey apiKey = new ApiKey();
        apiKey.setCompanyName(companyName);
        apiKey.setApiKey(hashApiKey);
        apiKey.setCreatedAt(LocalDateTime.now());
        apiKey.setActive(true);

        apiKeyRepo.save(apiKey);
        return rawKey; // Send raw key to user once
    }

    public boolean validateApiKey(String rawKey) {
        String hashed = ApiKeyUtil.hashApiKey(rawKey);
        return apiKeyRepo.findByApiKey(hashed).isPresent();
    }
}