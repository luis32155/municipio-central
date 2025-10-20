package pe.com.municipio.documents.infrastructure.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.com.municipio.documents.domain.model.*;
import pe.com.municipio.documents.domain.port.MetadataRepositoryPort;
import pe.com.municipio.documents.infrastructure.persistence.entity.DocumentEntity;
import pe.com.municipio.documents.infrastructure.persistence.entity.DocumentVersionEntity;
import pe.com.municipio.documents.infrastructure.persistence.entity.SignatureEntity;
import pe.com.municipio.documents.infrastructure.persistence.repository.DocumentR2dbcRepository;
import pe.com.municipio.documents.infrastructure.persistence.repository.DocumentVersionR2dbcRepository;
import pe.com.municipio.documents.infrastructure.persistence.repository.SignatureR2dbcRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class MetadataR2dbcAdapter implements MetadataRepositoryPort {

    private final DocumentR2dbcRepository docRepo;
    private final DocumentVersionR2dbcRepository verRepo;
    private final SignatureR2dbcRepository sigRepo;

    @Override
    public Mono<Document> upsertDocument(Document d) {
        DocumentEntity e = new DocumentEntity();
        e.id = d.id();
        e.recordId = d.recordId();
        e.type = d.type();
        e.title = d.title();
        e.status = d.status().name();
        e.createdAt = d.createdAt();
        e.updatedAt = d.updatedAt();
        return docRepo.save(e).map(this::toDomain);
    }

    @Override
    public Mono<Document> findDocument(UUID id) {
        return docRepo.findById(id).map(this::toDomain);
    }

    @Override
    public Mono<DocumentVersion> addVersion(DocumentVersion v) {
        DocumentVersionEntity e = new DocumentVersionEntity();
        e.id = v.id();
        e.documentId = v.documentId();
        e.version = v.version();
        e.filePath = v.filePath();
        e.hashSha256 = v.hashSha256();
        e.createdAt = v.createdAt();
        return verRepo.save(e).map(this::toDomain);
    }

    @Override
    public Mono<DocumentVersion> findVersionByDocAndNumber(UUID documentId, int version) {
        return verRepo.findByDocumentIdAndVersion(documentId, version).map(this::toDomain);
    }

    @Override
    public Flux<DocumentVersion> listVersions(UUID documentId) {
        return verRepo.findByDocumentIdOrderByVersionAsc(documentId).map(this::toDomain);
    }

    @Override
    public Mono<SignatureRecord> addSignature(SignatureRecord s) {
        SignatureEntity e = new SignatureEntity();
        e.id = s.id();
        e.documentVersionId = s.documentVersionId();
        e.signer = s.signer();
        e.algorithm = s.algorithm();
        e.signatureBase64 = s.signatureBase64();
        e.status = s.status().name();
        e.createdAt = s.createdAt();
        return sigRepo.save(e).map(this::toDomain);
    }

    @Override
    public Flux<SignatureRecord> listSignatures(UUID versionId) {
        return sigRepo.findByDocumentVersionId(versionId).map(this::toDomain);
    }

    private Document toDomain(DocumentEntity e) {
        return new Document(e.id, e.recordId, e.type, e.title, DocumentStatus.valueOf(e.status), e.createdAt, e.updatedAt);
    }

    private DocumentVersion toDomain(DocumentVersionEntity e) {
        return new DocumentVersion(e.id, e.documentId, e.version, e.filePath, e.hashSha256, e.createdAt);
    }

    private SignatureRecord toDomain(SignatureEntity e) {
        return new SignatureRecord(e.id, e.documentVersionId, e.signer, e.algorithm, e.signatureBase64, SignatureStatus.valueOf(e.status), e.createdAt);
    }
}
