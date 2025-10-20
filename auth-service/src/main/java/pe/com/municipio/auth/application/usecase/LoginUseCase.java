package pe.com.municipio.auth.application.usecase;

import reactor.core.publisher.Mono;

public interface LoginUseCase {
    Mono<String> login(String username, String rawPassword);
}