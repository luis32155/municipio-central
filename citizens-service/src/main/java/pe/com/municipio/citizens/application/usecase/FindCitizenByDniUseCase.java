package pe.com.municipio.citizens.application.usecase;

import pe.com.municipio.citizens.domain.model.Citizen;
import reactor.core.publisher.Mono;

public interface FindCitizenByDniUseCase {
    Mono<Citizen> find(String dni);
}