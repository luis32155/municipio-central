package pe.com.municipio.documents.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Service;
import pe.com.municipio.documents.domain.model.*;
import pe.com.municipio.documents.domain.port.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferUtils;
import reactor.util.function.Tuples;

import java.util.Base64;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.*;

@Service
@RequiredArgsConstructor
public class DocumentAppService implements DocumentService {

    private final PdfGeneratorPort pdfGen;
    private final MetadataRepositoryPort metadata;
    private final BinaryStoragePort storage;
    private final SignatureServicePort signer;

    @Value("${sign.enabled:true}")
    private boolean signEnabled;

    private static String sha256(byte[] data) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            return Base64.getEncoder().encodeToString(md.digest(data));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Mono<DocumentVersion> generateActa(String recordId, String type, String title) {
        UUID docId = UUID.randomUUID();
        Document doc = new Document(docId, recordId, type, title, DocumentStatus.ISSUED, Instant.now(), Instant.now());

        Map<String, Object> model = Map.of(
                "recordId", recordId, "type", type, "title", title, "issuedAt", Instant.now().toString()
        );

        return pdfGen.generate("acta-simple", model)
                .flatMap(bytes -> storage.save(bytes, "acta-%s.pdf".formatted(docId))
                        .map(path -> Tuples.of(bytes, path)))
                .flatMap(t -> {
                    byte[] bytes = t.getT1();
                    String path = t.getT2();
                    String hash = sha256(bytes);
                    DocumentVersion v1 = new DocumentVersion(UUID.randomUUID(), docId, 1, path, hash, Instant.now());
                    return metadata.upsertDocument(doc).then(metadata.addVersion(v1));
                });
    }


    @Override
    public Mono<DocumentVersion> uploadVersion(UUID documentId, Mono<FilePart> file) {
        return file
                .flatMap(fp -> toBytes(fp.content()))
                .flatMap(bytes -> storage.save(
                                bytes,
                                "doc-%s-%d.pdf".formatted(documentId, System.currentTimeMillis()))
                        .map(path -> Tuples.of(bytes, path)))
                .flatMap(t -> {
                    byte[] bytes = t.getT1();
                    String path = t.getT2();
                    return metadata.listVersions(documentId).count()
                            .flatMap(count -> {
                                int next = Math.toIntExact(count + 1);
                                String hash = sha256(bytes);
                                DocumentVersion v = new DocumentVersion(
                                        UUID.randomUUID(), documentId, next, path, hash, Instant.now());
                                return metadata.addVersion(v);
                            });
                });
    }


    @Override
    public Mono<Document> getDocument(UUID documentId) {
        return metadata.findDocument(documentId);
    }

    @Override
    public Flux<DocumentVersion> listVersions(UUID documentId) {
        return metadata.listVersions(documentId);
    }

    @Override
    public Mono<byte[]> getPdfBytes(UUID documentId, int version) {
        return metadata.findVersionByDocAndNumber(documentId, version)
                .flatMap(v -> storage.load(v.filePath()));
    }

    @Override
    public Mono<SignatureRecord> signVersion(UUID documentId, int version, String signerId) {
        if (!signEnabled) return Mono.error(new IllegalStateException("Firma digital deshabilitada"));
        return metadata.findVersionByDocAndNumber(documentId, version)
                .flatMap(v -> storage.load(v.filePath())
                        .flatMap(bytes -> signer.sign("SHA256withRSA", bytes)
                                .flatMap(sig -> {
                                    SignatureRecord rec = new SignatureRecord(
                                            UUID.randomUUID(), v.id(), signerId, "SHA256withRSA", sig, SignatureStatus.APPLIED, Instant.now()
                                    );
                                    return metadata.addSignature(rec);
                                })
                        )
                );
    }

    @Override
    public Flux<SignatureRecord> listSignatures(UUID documentId, int version) {
        return metadata.findVersionByDocAndNumber(documentId, version)
                .flatMapMany(v -> metadata.listSignatures(v.id()));
    }

    private Mono<byte[]> toBytes(Flux<DataBuffer> content) {
        return DataBufferUtils.join(content)
                .map(dataBuffer -> {
                    byte[] bytes = new byte[dataBuffer.readableByteCount()];
                    dataBuffer.read(bytes);
                    DataBufferUtils.release(dataBuffer);
                    return bytes;
                });
    }
}
