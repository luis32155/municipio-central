package pe.com.municipio.documents.domain.model;

import java.time.Instant;
import java.util.UUID;

public record DocumentVersion(
    UUID id,
    UUID documentId,
    int version,
    String filePath,
    String hashSha256,
    Instant createdAt
) {}
