package pe.com.municipio.auth.infrastructure.persistence;

import pe.com.municipio.auth.domain.model.User;
import pe.com.municipio.auth.domain.port.UserRepositoryPort;
import reactor.core.publisher.Mono;

import java.util.Set;
import java.util.UUID;

public class InMemoryUserRepository implements UserRepositoryPort {
    public Mono<User> findByUsername(String username) {
        return Mono.just(new User(UUID.randomUUID(), username, "$2a$10$7bH7xk4qB3cXG7F3a0oT9u5m1QkSqD5K2mZl0vW0J4h7vQ5bW3g1K", Set.of("ROLE_ADMIN"), true));
    }
}