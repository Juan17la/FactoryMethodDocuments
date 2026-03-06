package processor;

import document.Document;

/**
 * Procesador concreto para documentos de tipo Declaración Tributaria (TAX_DECLARATION).
 */
public class TaxDeclarationProcessor extends DocumentProcessor {

    @Override
    protected boolean validate(Document document) {
        System.out.println("  [TaxDeclarationProcessor] Verificando período fiscal y RUT/NIT del declarante...");
        return document.getContent() != null && !document.getContent().isEmpty();
    }

    @Override
    protected void parse(Document document) {
        System.out.println("  [TaxDeclarationProcessor] Extrayendo base gravable, retenciones y saldos...");
    }

    @Override
    protected void transform(Document document) {
        System.out.println("  [TaxDeclarationProcessor] Calculando totales y aplicando tarifas vigentes...");
    }

    @Override
    protected void store(Document document) {
        System.out.println("  [TaxDeclarationProcessor] Enviando declaración al módulo de obligaciones tributarias...");
    }

    @Override
    public String getProcessorName() {
        return "TaxDeclarationProcessor";
    }
}
