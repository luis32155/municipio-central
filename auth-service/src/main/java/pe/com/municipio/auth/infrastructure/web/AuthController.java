package pe.com.municipio.auth.infrastructure.web;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.com.municipio.auth.application.usecase.LoginUseCase;
import reactor.core.publisher.Mono;

record LoginRequest(String username, String password) {
}

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final LoginUseCase loginUseCase;

    @PostMapping("/login")
    public Mono<ResponseEntity<String>> login(@RequestBody LoginRequest req) {
        return loginUseCase.login(req.username(), req.password()).map(ResponseEntity::ok);
    }
}