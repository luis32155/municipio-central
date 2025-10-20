package pe.com.municipio.documents.infrastructure.persistence.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;
import java.util.UUID;

@Table("document_versions")
public class DocumentVersionEntity {
    @Id public UUID id;
    public UUID documentId;
    public int version;
    public String filePath;
    public String hashSha256;
    public Instant createdAt;
}
