package pe.com.municipio.records.domain.model;

import java.time.LocalDate;
import java.util.UUID;

public record Record(UUID id, RecordType type, String place, LocalDate dateOfEvent, RecordStatus status,
                     UUID citizenId) {
}