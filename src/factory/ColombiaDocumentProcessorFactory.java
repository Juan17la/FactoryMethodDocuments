package factory;

import document.CountryMetadata;
import document.Document;

/**
 * Fábrica concreta que aplica las reglas específicas del marco regulatorio colombiano (DIAN).
 * Extiende {@link ConcreteDocumentProcessorFactory} para reutilizar la selección de procesador
 * por tipo de documento, añadiendo antes la impresión de los metadatos tributarios colombianos.
 */
public class ColombiaDocumentProcessorFactory extends ConcreteDocumentProcessorFactory {

    /**
     * Imprime los campos regulatorios DIAN del documento (NIT, resolución y fecha de autorización)
     * antes de delegar el procesamiento al procesador correspondiente al tipo de documento.
     */
    @Override
    public boolean processDocument(Document document) {
        CountryMetadata meta = document.getCountryMetadata();
        System.out.println("  [Colombia/DIAN] NIT Empresa: " + meta.get("nitEmpresa")
                + " | Resolución DIAN: " + meta.get("resolucionDIAN")
                + " | Fecha Autorización: " + meta.get("fechaAutorizacion"));
        return super.processDocument(document);
    }
}
