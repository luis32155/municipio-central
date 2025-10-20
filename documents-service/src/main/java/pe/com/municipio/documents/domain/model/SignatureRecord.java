package pe.com.municipio.documents.domain.model;

import java.time.Instant;
import java.util.UUID;

public record SignatureRecord(
    UUID id,
    UUID documentVersionId,
    String signer,
    String algorithm,
    String signatureBase64,
    SignatureStatus status,
    Instant createdAt
) {}
