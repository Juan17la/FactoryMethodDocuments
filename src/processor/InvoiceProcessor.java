package processor;

import document.Document;

/**
 * Procesador concreto para documentos de tipo Factura Electrónica (INVOICE).
 */
public class InvoiceProcessor extends DocumentProcessor {

    @Override
    protected boolean validate(Document document) {
        System.out.println("  [InvoiceProcessor] Validando estructura de factura electrónica...");
        return document.getContent() != null && !document.getContent().isEmpty();
    }

    @Override
    protected void parse(Document document) {
        System.out.println("  [InvoiceProcessor] Extrayendo número de factura, montos e impuestos...");
    }

    @Override
    protected void transform(Document document) {
        System.out.println("  [InvoiceProcessor] Normalizando moneda y formato de fechas...");
    }

    @Override
    protected void store(Document document) {
        System.out.println("  [InvoiceProcessor] Almacenando factura en el sistema contable...");
    }

    @Override
    public String getProcessorName() {
        return "InvoiceProcessor";
    }
}
