package processor;

import document.Document;

/**
 * Procesador concreto para documentos de tipo Reporte Financiero (FINANCIAL_REPORT).
 */
public class FinancialReportProcessor extends DocumentProcessor {

    @Override
    protected boolean validate(Document document) {
        System.out.println("  [FinancialReportProcessor] Validando período y estructura del reporte...");
        return document.getContent() != null && !document.getContent().isEmpty();
    }

    @Override
    protected void parse(Document document) {
        System.out.println("  [FinancialReportProcessor] Extrayendo indicadores financieros y períodos...");
    }

    @Override
    protected void transform(Document document) {
        System.out.println("  [FinancialReportProcessor] Consolidando datos bajo estándares contables (NIIF/GAAP)...");
    }

    @Override
    protected void store(Document document) {
        System.out.println("  [FinancialReportProcessor] Publicando reporte en el módulo de inteligencia de negocio...");
    }

    @Override
    public String getProcessorName() {
        return "FinancialReportProcessor";
    }
}
