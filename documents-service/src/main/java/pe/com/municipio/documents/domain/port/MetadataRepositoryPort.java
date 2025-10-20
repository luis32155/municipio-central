package pe.com.municipio.documents.domain.port;

import pe.com.municipio.documents.domain.model.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface MetadataRepositoryPort {
    Mono<Document> upsertDocument(Document doc);
    Mono<Document> findDocument(UUID id);

    Mono<DocumentVersion> addVersion(DocumentVersion version);
    Mono<DocumentVersion> findVersionByDocAndNumber(UUID documentId, int version);
    Flux<DocumentVersion> listVersions(UUID documentId);

    Mono<SignatureRecord> addSignature(SignatureRecord sig);
    Flux<SignatureRecord> listSignatures(UUID versionId);
}
