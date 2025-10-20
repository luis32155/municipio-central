package pe.com.municipio.documents.infrastructure.signature;

import org.springframework.stereotype.Component;
import pe.com.municipio.documents.domain.port.SignatureServicePort;
import reactor.core.publisher.Mono;

import java.security.KeyPair;
import java.security.Signature;
import java.util.Base64;

@Component
public class RsaSignatureAdapter implements SignatureServicePort {

    private final KeyPair keyPair;

    public RsaSignatureAdapter(KeyPair keyPair) {
        this.keyPair = keyPair;
    }

    @Override
    public Mono<String> sign(String algorithm, byte[] data) {
        return Mono.fromCallable(() -> {
            Signature sig = Signature.getInstance(algorithm);
            sig.initSign(keyPair.getPrivate());
            sig.update(data);
            return Base64.getEncoder().encodeToString(sig.sign());
        });
    }

    @Override
    public Mono<Boolean> verify(String algorithm, byte[] data, String signatureBase64) {
        return Mono.fromCallable(() -> {
            Signature sig = Signature.getInstance(algorithm);
            sig.initVerify(keyPair.getPublic());
            sig.update(data);
            return sig.verify(Base64.getDecoder().decode(signatureBase64));
        });
    }
}
