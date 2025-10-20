package pe.com.municipio.auth.domain.port;

import reactor.core.publisher.Mono;

import java.util.Map;

public interface TokenProviderPort {
    Mono<String> issue(Map<String, Object> claims);

    Mono<Boolean> validate(String token);
}