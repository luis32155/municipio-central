package pe.com.municipio.documents.infrastructure.persistence.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import pe.com.municipio.documents.infrastructure.persistence.entity.SignatureEntity;
import reactor.core.publisher.Flux;

import java.util.UUID;

public interface SignatureR2dbcRepository extends ReactiveCrudRepository<SignatureEntity, UUID> {
    Flux<SignatureEntity> findByDocumentVersionId(UUID versionId);
}
