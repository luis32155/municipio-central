package pe.com.municipio.citizens.infrastructure.web;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pe.com.municipio.citizens.application.usecase.*;
import pe.com.municipio.citizens.domain.model.Citizen;
import reactor.core.publisher.Mono;

record CitizenRequest(String dni, String nombre, String apellido) {
}

@RestController
@RequestMapping("/api/citizens")
@RequiredArgsConstructor
public class CitizenController {
    private final RegisterCitizenUseCase register;
    private final FindCitizenByDniUseCase findByDni;

    @PostMapping
    public Mono<String> create(@RequestBody CitizenRequest req) {
        return register.register(req.dni(), req.nombre(), req.apellido());
    }

    @GetMapping("/{dni}")
    public Mono<Citizen> get(@PathVariable String dni) {
        return findByDni.find(dni);
    }
}