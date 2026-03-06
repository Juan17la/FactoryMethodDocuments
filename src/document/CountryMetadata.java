package document;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Contiene los campos regulatorios específicos del país asociado a un documento.
 * Cada país gestiona un conjunto distinto de claves (NIT, RFC, CUIT, RUT, etc.)
 * que las fábricas concretas por país leen e imprimen durante el procesamiento.
 */
public class CountryMetadata {

    private final Country country;
    private final Map<String, String> fields = new LinkedHashMap<>();

    public CountryMetadata(Country country) {
        this.country = country;
    }

    public void set(String key, String value) {
        fields.put(key, value);
    }

    public String get(String key) {
        return fields.getOrDefault(key, "");
    }

    public Map<String, String> getFields() {
        return fields;
    }

    public Country getCountry() {
        return country;
    }

    /** Devuelve todos los campos como una línea separada por " | " para ser usada en logs. */
    public String summary() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : fields.entrySet()) {
            if (sb.length() > 0) sb.append(" | ");
            sb.append(entry.getKey()).append(": ").append(entry.getValue());
        }
        return sb.toString();
    }
}
