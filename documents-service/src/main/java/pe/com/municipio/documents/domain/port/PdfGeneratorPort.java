package pe.com.municipio.documents.domain.port;

import reactor.core.publisher.Mono;
import java.util.Map;

public interface PdfGeneratorPort {
    Mono<byte[]> generate(String templateName, Map<String, Object> data);
}
