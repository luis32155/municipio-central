package pe.com.municipio.documents.infrastructure.persistence.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;
import java.util.UUID;

@Table("signatures")
public class SignatureEntity {
    @Id public UUID id;
    public UUID documentVersionId;
    public String signer;
    public String algorithm;
    public String signatureBase64;
    public String status;
    public Instant createdAt;
}
