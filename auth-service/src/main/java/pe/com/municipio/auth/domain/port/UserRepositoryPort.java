package pe.com.municipio.auth.domain.port;

import pe.com.municipio.auth.domain.model.User;
import reactor.core.publisher.Mono;

public interface UserRepositoryPort {
    Mono<User> findByUsername(String username);
}