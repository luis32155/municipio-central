package pe.com.municipio.auth.domain.model;

import java.util.Set;
import java.util.UUID;

public record User(UUID id, String username, String passwordHash, Set<String> roles, boolean active) {
}