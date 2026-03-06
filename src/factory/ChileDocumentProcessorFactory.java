package factory;

import document.CountryMetadata;
import document.Document;

/**
 * Fábrica concreta que aplica las reglas del Servicio de Impuestos Internos (SII) de Chile.
 * Extiende {@link ConcreteDocumentProcessorFactory} para reutilizar la selección de procesador
 * por tipo de documento, añadiendo antes la impresión de los metadatos tributarios chilenos.
 */
public class ChileDocumentProcessorFactory extends ConcreteDocumentProcessorFactory {

    /**
     * Imprime los campos regulatorios SII del documento (RUT, folio SII y código de autorización)
     * antes de delegar el procesamiento al procesador correspondiente al tipo de documento.
     */
    @Override
    public boolean processDocument(Document document) {
        CountryMetadata meta = document.getCountryMetadata();
        System.out.println("  [Chile/SII] RUT Empresa: " + meta.get("rutEmpresa")
                + " | Folio SII: " + meta.get("folioSII")
                + " | Código Autorización: " + meta.get("codigoAutorizacion"));
        return super.processDocument(document);
    }
}
