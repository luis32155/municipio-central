package pe.com.municipio.records.infrastructure.persistence.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import pe.com.municipio.records.infrastructure.persistence.entity.RecordEntity;

import java.util.UUID;

public interface SpringDataRecordRepository extends ReactiveCrudRepository<RecordEntity, UUID> {
}