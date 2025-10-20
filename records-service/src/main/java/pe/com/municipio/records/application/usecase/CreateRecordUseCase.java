package pe.com.municipio.records.application.usecase;

import reactor.core.publisher.Mono;

import java.util.UUID;

public interface CreateRecordUseCase {
    Mono<UUID> create(String type, String place, String date, UUID citizenId);
}