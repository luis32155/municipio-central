package pe.com.municipio.citizens.application.usecase;

import reactor.core.publisher.Mono;

public interface RegisterCitizenUseCase {
    Mono<String> register(String dni, String nombre, String apellido);
}