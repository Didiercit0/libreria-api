package dev.axion.libreria_api.usuarios.application.dto;

import dev.axion.libreria_api.usuarios.domain.model.Rol;

public record RegistroRequest(String nombre, String email, String password, Rol rol) {}