package pe.com.municipio.documents.infrastructure.pdf;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Component;
import pe.com.municipio.documents.domain.port.PdfGeneratorPort;
import reactor.core.publisher.Mono;

import java.io.ByteArrayOutputStream;
import java.util.Map;

@Component
public class OpenPdfGeneratorAdapter implements PdfGeneratorPort {

    @Override
    public Mono<byte[]> generate(String templateName, Map<String, Object> data) {
        return Mono.fromSupplier(() -> {
            try {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                Document doc = new Document(PageSize.A4);
                PdfWriter.getInstance(doc, baos);
                doc.open();

                doc.add(new Paragraph("Municipio Central - " + data.getOrDefault("title","Acta"), FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16)));
                doc.add(new Paragraph("Tipo: " + data.getOrDefault("type","ACTA")));
                doc.add(new Paragraph("Record ID: " + data.get("recordId")));
                doc.add(new Paragraph("Fecha Emisión: " + data.get("issuedAt")));
                doc.add(new Paragraph(" "));
                doc.add(new Paragraph("Contenido del acta generado automáticamente."));

                doc.close();
                return baos.toByteArray();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }
}
