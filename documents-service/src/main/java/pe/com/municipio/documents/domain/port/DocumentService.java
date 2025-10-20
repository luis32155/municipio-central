package pe.com.municipio.documents.domain.port;

import org.springframework.http.codec.multipart.FilePart;
import pe.com.municipio.documents.domain.model.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface DocumentService {
    Mono<DocumentVersion> generateActa(String recordId, String type, String title);
    Mono<DocumentVersion> uploadVersion(UUID documentId, Mono<FilePart> file);
    Mono<Document> getDocument(UUID documentId);
    Flux<DocumentVersion> listVersions(UUID documentId);
    Mono<byte[]> getPdfBytes(UUID documentId, int version);
    Mono<SignatureRecord> signVersion(UUID documentId, int version, String signer);
    Flux<SignatureRecord> listSignatures(UUID documentId, int version);
}
