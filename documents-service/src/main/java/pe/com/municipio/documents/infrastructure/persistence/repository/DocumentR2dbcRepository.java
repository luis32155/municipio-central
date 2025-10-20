package pe.com.municipio.documents.infrastructure.persistence.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import pe.com.municipio.documents.infrastructure.persistence.entity.DocumentEntity;

import java.util.UUID;

public interface DocumentR2dbcRepository extends ReactiveCrudRepository<DocumentEntity, UUID> {}
