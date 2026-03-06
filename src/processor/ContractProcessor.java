package processor;

import document.Document;

/**
 * Procesador concreto para documentos de tipo Contrato Legal (CONTRACT).
 */
public class ContractProcessor extends DocumentProcessor {

    @Override
    protected boolean validate(Document document) {
        System.out.println("  [ContractProcessor] Verificando firmas y partes del contrato...");
        return document.getContent() != null && !document.getContent().isEmpty();
    }

    @Override
    protected void parse(Document document) {
        System.out.println("  [ContractProcessor] Extrayendo cláusulas, partes y vigencia...");
    }

    @Override
    protected void transform(Document document) {
        System.out.println("  [ContractProcessor] Estandarizando formato jurídico del documento...");
    }

    @Override
    protected void store(Document document) {
        System.out.println("  [ContractProcessor] Registrando contrato en el repositorio legal...");
    }

    @Override
    public String getProcessorName() {
        return "ContractProcessor";
    }
}
