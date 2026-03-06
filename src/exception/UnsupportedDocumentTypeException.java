package exception;

import document.DocumentType;

/**
 * Excepción lanzada cuando se solicita un procesador para un tipo de documento
 * que no está soportado por el sistema.
 */
public class UnsupportedDocumentTypeException extends RuntimeException {

    private final DocumentType documentType;

    public UnsupportedDocumentTypeException(DocumentType documentType) {
        super(String.format("Tipo de documento no soportado: %s", documentType));
        this.documentType = documentType;
    }

    public UnsupportedDocumentTypeException(String message) {
        super(message);
        this.documentType = null;
    }

    public DocumentType getDocumentType() {
        return documentType;
    }
}
