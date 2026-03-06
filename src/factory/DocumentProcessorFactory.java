package factory;

import document.Country;
import document.Document;
import document.DocumentType;
import processor.DocumentProcessor;

/**
 * Clase abstracta que define el Factory Method para crear procesadores de documentos.
 *
 * <p>Esta es la clase "Creator" del patrón Factory Method. Declara el método de fábrica
 * {@link #createProcessor(DocumentType)} que las subclases deben implementar para
 * instanciar el procesador concreto apropiado.
 *
 * <p>También provee el método {@link #processDocument(Document)} que usa internamente
 * el factory method, desacoplando al cliente del tipo concreto del procesador.
 */
public abstract class DocumentProcessorFactory {

    /**
     * Factory Method: las subclases concretas deben implementar este método
     * y retornar el procesador adecuado para el tipo de documento recibido.
     *
     * @param type El tipo de documento que se desea procesar.
     * @return Una instancia de {@link DocumentProcessor} apropiada para el tipo.
     */
    public abstract DocumentProcessor createProcessor(DocumentType type);

    /**
     * Método de alto nivel que usa el factory method para obtener el procesador
     * y ejecutar el procesamiento completo del documento.
     *
     * @param document El documento a procesar.
     * @return {@code true} si el procesamiento fue exitoso; {@code false} en caso contrario.
     */
    public boolean processDocument(Document document) {
        DocumentProcessor processor = createProcessor(document.getType());
        return processor.process(document);
    }

    /**
     * Selecciona y retorna la fábrica concreta correspondiente al país del documento.
     * Este método es el punto de entrada del cliente: le evita conocer qué subclase
     * de fábrica instanciar para cada país.
     *
     * @param country El país del documento a procesar.
     * @return La fábrica concreta asociada al país.
     */
    public static DocumentProcessorFactory forCountry(Country country) {
        switch (country) {
            case COLOMBIA:  return new ColombiaDocumentProcessorFactory();
            case MEXICO:    return new MexicoDocumentProcessorFactory();
            case ARGENTINA: return new ArgentinaDocumentProcessorFactory();
            case CHILE:     return new ChileDocumentProcessorFactory();
            default:        return new ConcreteDocumentProcessorFactory();
        }
    }
}
