package pe.com.municipio.records.application.usecase;

import pe.com.municipio.records.domain.model.Record;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface GetRecordUseCase {
    Mono<Record> get(UUID id);
}