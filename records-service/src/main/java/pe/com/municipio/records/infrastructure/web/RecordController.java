package pe.com.municipio.records.infrastructure.web;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pe.com.municipio.records.application.usecase.*;
import pe.com.municipio.records.domain.model.Record;
import reactor.core.publisher.Mono;

import java.util.*;

record CreateRecordRequest(String type, String place, String date, String citizenId) {
}

@RestController
@RequestMapping("/api/records")
@RequiredArgsConstructor
public class RecordController {
    private final CreateRecordUseCase createUseCase;
    private final GetRecordUseCase getUseCase;

    @PostMapping
    public Mono<UUID> create(@RequestBody CreateRecordRequest req) {
        return createUseCase.create(req.type(), req.place(), req.date(), UUID.fromString(req.citizenId()));
    }

    @GetMapping("/{id}")
    public Mono<Record> get(@PathVariable UUID id) {
        return getUseCase.get(id);
    }
}