package pe.com.municipio.records.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.com.municipio.records.application.usecase.*;
import pe.com.municipio.records.domain.model.*;
import pe.com.municipio.records.domain.model.Record;
import pe.com.municipio.records.domain.port.RecordRepositoryPort;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RecordService implements CreateRecordUseCase, GetRecordUseCase {
    private final RecordRepositoryPort repository;

    public Mono<UUID> create(String type, String place, String date, UUID citizenId) {
        RecordType t = RecordType.valueOf(type.toUpperCase());
        Record record = new Record(UUID.randomUUID(), t, place, LocalDate.parse(date), RecordStatus.PENDIENTE, citizenId);
        return repository.save(record).map(Record::id);
    }

    public Mono<Record> get(UUID id) {
        return repository.findById(id);
    }
}