package pe.com.municipio.citizens.domain.model;

import java.util.UUID;

public record Citizen(UUID id, String dni, String nombre, String apellido) {
}