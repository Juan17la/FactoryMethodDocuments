package factory;

import document.CountryMetadata;
import document.Document;

/**
 * Fábrica concreta que aplica las reglas de la Administración Federal de Ingresos Públicos
 * (AFIP) de Argentina. Extiende {@link ConcreteDocumentProcessorFactory} para reutilizar la
 * selección de procesador por tipo, añadiendo antes la impresión de los metadatos argentinos.
 */
public class ArgentinaDocumentProcessorFactory extends ConcreteDocumentProcessorFactory {

    /**
     * Imprime los campos regulatorios AFIP del documento (CUIT, tipo de comprobante y punto de venta)
     * antes de delegar el procesamiento al procesador correspondiente al tipo de documento.
     */
    @Override
    public boolean processDocument(Document document) {
        CountryMetadata meta = document.getCountryMetadata();
        System.out.println("  [Argentina/AFIP] CUIT Empresa: " + meta.get("cuitEmpresa")
                + " | Tipo Comprobante: " + meta.get("tipoComprobanteAFIP")
                + " | Punto de Venta: " + meta.get("puntoVenta"));
        return super.processDocument(document);
    }
}
