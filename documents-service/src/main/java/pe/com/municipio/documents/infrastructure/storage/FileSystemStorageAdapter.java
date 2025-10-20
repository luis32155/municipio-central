package pe.com.municipio.documents.infrastructure.storage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import pe.com.municipio.documents.domain.port.BinaryStoragePort;
import reactor.core.publisher.Mono;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Component
public class FileSystemStorageAdapter implements BinaryStoragePort {

    @Value("${storage.local.base-path:./data/docs}")
    private String basePath;

    @Override
    public Mono<String> save(byte[] content, String suggestedName) {
        return Mono.fromCallable(() -> {
            Path base = Path.of(basePath);
            Files.createDirectories(base);
            String fileName = suggestedName != null ? suggestedName : UUID.randomUUID() + ".pdf";
            Path file = base.resolve(fileName);
            Files.write(file, content);
            return file.toAbsolutePath().toString();
        });
    }

    @Override
    public Mono<byte[]> load(String path) {
        return Mono.fromCallable(() -> Files.readAllBytes(Path.of(path)));
    }
}
