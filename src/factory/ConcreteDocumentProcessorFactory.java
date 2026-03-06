package factory;

import document.DocumentType;
import exception.UnsupportedDocumentTypeException;
import processor.ContractProcessor;
import processor.DigitalCertificateProcessor;
import processor.DocumentProcessor;
import processor.FinancialReportProcessor;
import processor.InvoiceProcessor;
import processor.TaxDeclarationProcessor;

/**
 * Fábrica concreta que implementa el Factory Method para crear el procesador
 * correcto según el tipo de documento solicitado.
 *
 * <p>Es el único punto del sistema donde se decide qué implementación concreta
 * de {@link DocumentProcessor} se instancia, manteniendo al resto del código
 * desacoplado de las clases concretas.
 */
public class ConcreteDocumentProcessorFactory extends DocumentProcessorFactory {

    /**
     * Implementación del Factory Method.
     * Instancia y retorna el procesador correspondiente al tipo de documento recibido.
     *
     * @param type El tipo de documento.
     * @return El procesador adecuado para el tipo solicitado.
     * @throws UnsupportedDocumentTypeException Si el tipo de documento no tiene procesador registrado.
     */
    @Override
    public DocumentProcessor createProcessor(DocumentType type) {
        switch (type) {
            case INVOICE:
                return new InvoiceProcessor();
            case CONTRACT:
                return new ContractProcessor();
            case FINANCIAL_REPORT:
                return new FinancialReportProcessor();
            case DIGITAL_CERTIFICATE:
                return new DigitalCertificateProcessor();
            case TAX_DECLARATION:
                return new TaxDeclarationProcessor();
            default:
                throw new UnsupportedDocumentTypeException(type);
        }
    }
}
