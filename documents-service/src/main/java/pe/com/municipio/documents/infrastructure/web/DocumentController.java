package pe.com.municipio.documents.infrastructure.web;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.web.bind.annotation.*;
import pe.com.municipio.documents.domain.model.*;
import pe.com.municipio.documents.domain.port.DocumentService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService svc;

    @PostMapping(value = "/actas", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Mono<DocumentVersion> generateActa(@RequestBody Map<String, String> req) {
        return svc.generateActa(
                req.get("recordId"),
                req.getOrDefault("type","ACTA"),
                req.getOrDefault("title","Acta Municipal")
        );
    }

    @PostMapping(value = "/{documentId}/versions", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Mono<DocumentVersion> upload(@PathVariable UUID documentId, @RequestPart("file") Mono<FilePart> file) {
        return svc.uploadVersion(documentId, file);
    }

    @GetMapping("/{documentId}")
    public Mono<Document> get(@PathVariable UUID documentId) {
        return svc.getDocument(documentId);
    }

    @GetMapping("/{documentId}/versions")
    public Flux<DocumentVersion> versions(@PathVariable UUID documentId) {
        return svc.listVersions(documentId);
    }

    @GetMapping(value = "/{documentId}/versions/{version}/download", produces = MediaType.APPLICATION_PDF_VALUE)
    public Mono<byte[]> download(@PathVariable UUID documentId, @PathVariable int version) {
        return svc.getPdfBytes(documentId, version);
    }

    @PostMapping("/{documentId}/versions/{version}/sign")
    public Mono<SignatureRecord> sign(@PathVariable UUID documentId, @PathVariable int version, @RequestParam String signer) {
        return svc.signVersion(documentId, version, signer);
    }

    @GetMapping("/{documentId}/versions/{version}/signatures")
    public Flux<SignatureRecord> signatures(@PathVariable UUID documentId, @PathVariable int version) {
        return svc.listSignatures(documentId, version);
    }
}
