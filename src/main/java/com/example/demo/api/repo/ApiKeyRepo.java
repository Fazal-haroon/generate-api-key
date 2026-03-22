package com.example.demo.api.repo;

import com.example.demo.api.models.ApiKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApiKeyRepo extends JpaRepository<ApiKey, Long> {

    Optional<ApiKey> findByApiKey(String apiKey);
}