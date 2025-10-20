package pe.com.municipio.documents.infrastructure.persistence.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import pe.com.municipio.documents.infrastructure.persistence.entity.DocumentVersionEntity;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface DocumentVersionR2dbcRepository extends ReactiveCrudRepository<DocumentVersionEntity, UUID> {
    Flux<DocumentVersionEntity> findByDocumentIdOrderByVersionAsc(UUID documentId);
    Mono<DocumentVersionEntity> findByDocumentIdAndVersion(UUID documentId, int version);
}
