package pe.com.municipio.citizens.domain.port;

import pe.com.municipio.citizens.domain.model.Citizen;
import reactor.core.publisher.Mono;

public interface CitizenRepositoryPort {
    Mono<Citizen> save(Citizen c);

    Mono<Citizen> findByDni(String dni);
}