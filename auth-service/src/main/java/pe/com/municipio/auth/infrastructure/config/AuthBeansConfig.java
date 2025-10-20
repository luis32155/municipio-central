package pe.com.municipio.auth.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pe.com.municipio.auth.domain.port.TokenProviderPort;
import pe.com.municipio.auth.domain.port.UserRepositoryPort;
import pe.com.municipio.auth.infrastructure.token.DummyTokenProvider;
import pe.com.municipio.auth.infrastructure.persistence.InMemoryUserRepository;

@Configuration
public class AuthBeansConfig {
    @Bean
    public TokenProviderPort tokenProviderPort() {
        return new DummyTokenProvider();
    }

    @Bean
    public UserRepositoryPort userRepositoryPort() {
        return new InMemoryUserRepository();
    }
}