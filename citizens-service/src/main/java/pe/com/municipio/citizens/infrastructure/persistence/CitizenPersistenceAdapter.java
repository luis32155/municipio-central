package pe.com.municipio.citizens.infrastructure.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.com.municipio.citizens.domain.model.Citizen;
import pe.com.municipio.citizens.domain.port.CitizenRepositoryPort;
import pe.com.municipio.citizens.infrastructure.persistence.entity.CitizenEntity;
import pe.com.municipio.citizens.infrastructure.persistence.repository.SpringDataCitizenRepository;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class CitizenPersistenceAdapter implements CitizenRepositoryPort {
    private final SpringDataCitizenRepository repo;

    public Mono<Citizen> save(Citizen c) {
        CitizenEntity e = new CitizenEntity();
        e.id = c.id();
        e.dni = c.dni();
        e.nombre = c.nombre();
        e.apellido = c.apellido();
        return repo.save(e).map(this::toDomain);
    }

    public Mono<Citizen> findByDni(String dni) {
        return repo.findByDni(dni).map(this::toDomain);
    }

    private Citizen toDomain(CitizenEntity e) {
        return new Citizen(e.id, e.dni, e.nombre, e.apellido);
    }
}