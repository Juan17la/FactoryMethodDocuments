package factory;

import document.CountryMetadata;
import document.Document;

/**
 * Fábrica concreta que aplica las reglas del Servicio de Administración Tributaria (SAT) de México.
 * Extiende {@link ConcreteDocumentProcessorFactory} para reutilizar la selección de procesador
 * por tipo de documento, añadiendo antes la impresión de los metadatos fiscales mexicanos.
 */
public class MexicoDocumentProcessorFactory extends ConcreteDocumentProcessorFactory {

    /**
     * Imprime los campos regulatorios SAT del documento (RFC, UUID fiscal y régimen fiscal)
     * antes de delegar el procesamiento al procesador correspondiente al tipo de documento.
     */
    @Override
    public boolean processDocument(Document document) {
        CountryMetadata meta = document.getCountryMetadata();
        System.out.println("  [México/SAT] RFC Empresa: " + meta.get("rfcEmpresa")
                + " | UUID Fiscal: " + meta.get("uuidFiscal")
                + " | Régimen Fiscal: " + meta.get("regimenFiscal"));
        return super.processDocument(document);
    }
}
