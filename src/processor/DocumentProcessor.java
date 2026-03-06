package processor;

import document.Document;

/**
 * Clase abstracta base que define el contrato para todos los procesadores de documentos.
 *
 * <p>Implementa el patrón Factory Method: la subclase concreta decide cómo ejecutar
 * cada etapa del procesamiento sin alterar el flujo general definido en {@link #process(Document)}.
 */
public abstract class DocumentProcessor {

    /**
     * Método plantilla que orquesta el flujo completo de procesamiento.
     * Las subclases implementan cada paso individualmente.
     *
     * @param document El documento a procesar.
     * @return {@code true} si el procesamiento fue exitoso; {@code false} en caso contrario.
     */
    public final boolean process(Document document) {
        System.out.println("[" + getProcessorName() + "] Iniciando procesamiento: " + document);

        if (!validate(document)) {
            System.out.println("[" + getProcessorName() + "] Validación fallida para: " + document.getId());
            return false;
        }

        parse(document);
        transform(document);
        store(document);

        System.out.println("[" + getProcessorName() + "] Procesamiento completado: " + document.getId());
        return true;
    }

    /**
     * Valida que el documento cumple los requisitos mínimos para ser procesado.
     *
     * @param document El documento a validar.
     * @return {@code true} si el documento es válido.
     */
    protected abstract boolean validate(Document document);

    /**
     * Analiza y extrae la información relevante del contenido del documento.
     *
     * @param document El documento a analizar.
     */
    protected abstract void parse(Document document);

    /**
     * Aplica las transformaciones necesarias sobre el documento.
     *
     * @param document El documento a transformar.
     */
    protected abstract void transform(Document document);

    /**
     * Persiste o envía el resultado del procesamiento a su destino final.
     *
     * @param document El documento procesado.
     */
    protected abstract void store(Document document);

    /**
     * Devuelve el nombre descriptivo del procesador, usado en logs.
     *
     * @return Nombre del procesador.
     */
    public abstract String getProcessorName();
}
