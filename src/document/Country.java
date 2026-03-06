package document;

/**
 * Enum que representa los países atendidos por el sistema GlobalDocs.
 * Cada valor incluye un nombre legible utilizado en la interfaz y en los logs de procesamiento.
 */
public enum Country {

    COLOMBIA("Colombia"),
    MEXICO("México"),
    ARGENTINA("Argentina"),
    CHILE("Chile");

    private final String displayName;

    Country(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
