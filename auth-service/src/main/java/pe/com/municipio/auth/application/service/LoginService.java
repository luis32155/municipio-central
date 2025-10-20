package pe.com.municipio.auth.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import pe.com.municipio.auth.application.usecase.LoginUseCase;
import pe.com.municipio.auth.domain.port.TokenProviderPort;
import pe.com.municipio.auth.domain.port.UserRepositoryPort;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class LoginService implements LoginUseCase {
    private final UserRepositoryPort userRepo;
    private final TokenProviderPort tokenProvider;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public Mono<String> login(String username, String rawPassword) {
        return userRepo.findByUsername(username)
                .flatMap(u -> encoder.matches(rawPassword, u.passwordHash())
                        ? tokenProvider.issue(Map.of("sub", u.username(), "roles", String.join(",", u.roles())))
                        : Mono.error(new RuntimeException("Credenciales inválidas")));
    }
}