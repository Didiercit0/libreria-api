package dev.axion.libreria_api.usuarios.application.dto;

public record AuthResponse(String token, String email, String rol) {}