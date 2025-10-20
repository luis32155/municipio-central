package pe.com.municipio.auth.infrastructure.token;

import pe.com.municipio.auth.domain.port.TokenProviderPort;
import reactor.core.publisher.Mono;

import java.util.Base64;
import java.util.Map;

public class DummyTokenProvider implements TokenProviderPort {
    public Mono<String> issue(Map<String, Object> claims) {
        return Mono.just(Base64.getEncoder().encodeToString(claims.toString().getBytes()));
    }

    public Mono<Boolean> validate(String token) {
        return Mono.just(true);
    }
}