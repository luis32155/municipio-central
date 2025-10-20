package pe.com.municipio.records.domain.port;

import pe.com.municipio.records.domain.model.*;
import pe.com.municipio.records.domain.model.Record;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.*;

public interface RecordRepositoryPort {
    Mono<Record> save(Record record);

    Mono<Record> findById(UUID id);

    Flux<Record> findByCitizenId(UUID citizenId);

    Flux<Record> findByType(RecordType type);
}