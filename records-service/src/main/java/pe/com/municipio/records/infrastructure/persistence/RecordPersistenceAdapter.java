package pe.com.municipio.records.infrastructure.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.com.municipio.records.domain.model.*;
import pe.com.municipio.records.domain.model.Record;
import pe.com.municipio.records.domain.port.RecordRepositoryPort;
import pe.com.municipio.records.infrastructure.persistence.entity.RecordEntity;
import pe.com.municipio.records.infrastructure.persistence.repository.SpringDataRecordRepository;
import reactor.core.publisher.*;

import java.util.*;

@Component
@RequiredArgsConstructor
public class RecordPersistenceAdapter implements RecordRepositoryPort {
    private final SpringDataRecordRepository repo;

    public Mono<Record> save(Record r) {
        RecordEntity e = new RecordEntity();
        e.id = r.id();
        e.type = r.type().name();
        e.place = r.place();
        e.dateOfEvent = r.dateOfEvent();
        e.status = r.status().name();
        e.citizenId = r.citizenId();
        return repo.save(e).map(this::toDomain);
    }

    public Mono<Record> findById(UUID id) {
        return repo.findById(id).map(this::toDomain);
    }

    public Flux<Record> findByCitizenId(UUID citizenId) {
        return repo.findAll().filter(e -> citizenId.equals(e.citizenId)).map(this::toDomain);
    }

    public Flux<Record> findByType(RecordType type) {
        return repo.findAll().filter(e -> type.name().equals(e.type)).map(this::toDomain);
    }

    private Record toDomain(RecordEntity e) {
        return new Record(e.id, RecordType.valueOf(e.type), e.place, e.dateOfEvent, RecordStatus.valueOf(e.status), e.citizenId);
    }
}