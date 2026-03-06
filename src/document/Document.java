package document;

import java.util.HashMap;
import java.util.Map;

/**
 * Representa un documento empresarial dentro del sistema.
 * Contiene toda la información necesaria para su identificación y procesamiento,
 * incluyendo los metadatos regulatorios específicos del país de origen.
 */
public class Document {

    private String id;
    private Country country;
    private DocumentType type;
    private DocumentFormat format;
    private String content;
    private Map<String, String> metadata;
    private CountryMetadata countryMetadata;

    public Document(String id, Country country, DocumentType type, DocumentFormat format, String content) {
        this.id = id;
        this.country = country;
        this.type = type;
        this.format = format;
        this.content = content;
        this.metadata = new HashMap<>();
        this.countryMetadata = new CountryMetadata(country);
    }

    public String getId() {
        return id;
    }

    public Country getCountry() {
        return country;
    }

    public DocumentType getType() {
        return type;
    }

    public DocumentFormat getFormat() {
        return format;
    }

    public String getContent() {
        return content;
    }

    public Map<String, String> getMetadata() {
        return metadata;
    }

    public CountryMetadata getCountryMetadata() {
        return countryMetadata;
    }

    public void addMetadata(String key, String value) {
        this.metadata.put(key, value);
    }

    @Override
    public String toString() {
        return String.format("Document{id='%s', country='%s', type=%s, format=%s}",
                id, country.getDisplayName(), type, format);
    }
}
