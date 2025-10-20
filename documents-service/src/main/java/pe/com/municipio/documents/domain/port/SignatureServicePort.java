package pe.com.municipio.documents.domain.port;

import reactor.core.publisher.Mono;

public interface SignatureServicePort {
    Mono<String> sign(String algorithm, byte[] data);
    Mono<Boolean> verify(String algorithm, byte[] data, String signatureBase64);
}
