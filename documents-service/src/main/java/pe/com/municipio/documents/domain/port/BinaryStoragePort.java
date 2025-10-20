package pe.com.municipio.documents.domain.port;

import reactor.core.publisher.Mono;

public interface BinaryStoragePort {
    Mono<String> save(byte[] content, String suggestedName);
    Mono<byte[]> load(String path);
}
