package pe.com.municipio.citizens.infrastructure.persistence.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import pe.com.municipio.citizens.infrastructure.persistence.entity.CitizenEntity;

import java.util.UUID;

public interface SpringDataCitizenRepository extends ReactiveCrudRepository<CitizenEntity, UUID> {
    reactor.core.publisher.Mono<CitizenEntity> findByDni(String dni);
}