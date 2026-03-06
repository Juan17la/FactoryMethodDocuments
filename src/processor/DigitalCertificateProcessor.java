package processor;

import document.Document;

/**
 * Procesador concreto para documentos de tipo Certificado Digital (DIGITAL_CERTIFICATE).
 */
public class DigitalCertificateProcessor extends DocumentProcessor {

    @Override
    protected boolean validate(Document document) {
        System.out.println("  [DigitalCertificateProcessor] Verificando integridad y vigencia del certificado...");
        return document.getContent() != null && !document.getContent().isEmpty();
    }

    @Override
    protected void parse(Document document) {
        System.out.println("  [DigitalCertificateProcessor] Extrayendo titular, autoridad emisora y fecha de expiración...");
    }

    @Override
    protected void transform(Document document) {
        System.out.println("  [DigitalCertificateProcessor] Convirtiendo a formato de almacenamiento estándar (X.509)...");
    }

    @Override
    protected void store(Document document) {
        System.out.println("  [DigitalCertificateProcessor] Registrando certificado en el almacén seguro de llaves...");
    }

    @Override
    public String getProcessorName() {
        return "DigitalCertificateProcessor";
    }
}
