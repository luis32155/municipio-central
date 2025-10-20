package pe.com.municipio.citizens.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.com.municipio.citizens.application.usecase.*;
import pe.com.municipio.citizens.domain.model.Citizen;
import pe.com.municipio.citizens.domain.port.CitizenRepositoryPort;
import reactor.core.publisher.Mono;

import java.util.*;

@Service
@RequiredArgsConstructor
public class CitizenService implements RegisterCitizenUseCase, FindCitizenByDniUseCase {
    private final CitizenRepositoryPort repo;

    public Mono<String> register(String dni, String nombre, String apellido) {
        Citizen c = new Citizen(UUID.randomUUID(), dni, nombre, apellido);
        return repo.save(c).map(cc -> cc.id().toString());
    }

    public Mono<Citizen> find(String dni) {
        return repo.findByDni(dni);
    }
}