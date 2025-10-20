package pe.com.municipio.documents.domain.model;

import java.time.Instant;
import java.util.UUID;

public record Document(
    UUID id,
    String recordId,
    String type,
    String title,
    DocumentStatus status,
    Instant createdAt,
    Instant updatedAt
) {}
