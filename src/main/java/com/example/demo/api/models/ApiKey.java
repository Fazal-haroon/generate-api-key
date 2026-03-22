package com.example.demo.api.models;

import lombok.Data;

import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "api_keys")
@Data
public class ApiKey {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String apiKey;
    @Column(nullable = false)
    private String companyName;
    @Column(nullable = false)
    private LocalDateTime createdAt;
    @Column(nullable = false)
    private boolean isActive;
}