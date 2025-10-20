package pe.com.municipio.documents.infrastructure.persistence.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;
import java.util.UUID;

@Table("documents")
public class DocumentEntity {
    @Id public UUID id;
    public String recordId;
    public String type;
    public String title;
    public String status;
    public Instant createdAt;
    public Instant updatedAt;
}
