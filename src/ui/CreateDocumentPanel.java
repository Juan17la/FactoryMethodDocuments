package ui;

import document.Country;
import document.CountryMetadata;
import document.Document;
import document.DocumentFormat;
import document.DocumentType;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class CreateDocumentPanel extends JPanel {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(1);

    private JComboBox<DocumentType>   typeCombo;
    private JComboBox<Country>        countryCombo;
    private JComboBox<DocumentFormat> formatCombo;

    // CardLayout panel that switches content based on selected document type
    private JPanel     typeDynPanel;
    private CardLayout typeCardLayout;

    // CardLayout panel that switches content based on selected country
    private JPanel     countryDynPanel;
    private CardLayout countryCardLayout;

    // Document type-specific fields
    private JTextField invoiceNumber, invoiceVendor, invoiceAmount;
    private JTextField contractTitle, contractParties, contractDuration;
    private JTextField reportPeriod, reportCurrency, reportDepartment;
    private JTextField certOwner, certIssuer, certValidUntil;
    private JTextField taxYear, taxId, taxFilingType;

    // Country-specific regulatory metadata fields
    private JTextField colNit, colResolucion, colFecha;
    private JTextField mexRfc, mexUuid, mexRegimen;
    private JTextField argCuit, argTipo, argPunto;
    private JTextField chiRut, chiFolio, chiCodigo;

    private DefaultTableModel tableModel;

    private final List<Document> documentStore;
    private final Runnable       onDocumentCreated;

    public CreateDocumentPanel(List<Document> documentStore, Runnable onDocumentCreated) {
        this.documentStore     = documentStore;
        this.onDocumentCreated = onDocumentCreated;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(buildFormPanel(), BorderLayout.NORTH);
        add(buildListPanel(), BorderLayout.CENTER);
    }

    // Builds the form with common selectors on top, then country metadata and type fields stacked,
    // and the create button at the bottom. Both dynamic sections use independent CardLayouts.
    private JPanel buildFormPanel() {
        JPanel form = new JPanel(new BorderLayout(4, 4));
        form.setBorder(BorderFactory.createTitledBorder("New Document"));

        typeCombo    = new JComboBox<>(DocumentType.values());
        countryCombo = new JComboBox<>(Country.values());
        formatCombo  = new JComboBox<>(DocumentFormat.values());

        JPanel commonRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 6));
        commonRow.add(new JLabel("Type:"));    commonRow.add(typeCombo);
        commonRow.add(new JLabel("Country:")); commonRow.add(countryCombo);
        commonRow.add(new JLabel("Format:"));  commonRow.add(formatCombo);

        // Country metadata panel â€” one card per country
        countryCardLayout = new CardLayout();
        countryDynPanel   = new JPanel(countryCardLayout);
        countryDynPanel.setBorder(BorderFactory.createTitledBorder("Country Regulatory Metadata"));
        countryDynPanel.add(buildColombiaCard(), Country.COLOMBIA.name());
        countryDynPanel.add(buildMexicoCard(),   Country.MEXICO.name());
        countryDynPanel.add(buildArgentinaCard(), Country.ARGENTINA.name());
        countryDynPanel.add(buildChileCard(),    Country.CHILE.name());

        // Document type-specific fields panel â€” one card per type
        typeCardLayout = new CardLayout();
        typeDynPanel   = new JPanel(typeCardLayout);
        typeDynPanel.setBorder(BorderFactory.createTitledBorder("Document Fields"));
        typeDynPanel.add(buildInvoiceCard(),     DocumentType.INVOICE.name());
        typeDynPanel.add(buildContractCard(),    DocumentType.CONTRACT.name());
        typeDynPanel.add(buildFinancialCard(),   DocumentType.FINANCIAL_REPORT.name());
        typeDynPanel.add(buildCertCard(),        DocumentType.DIGITAL_CERTIFICATE.name());
        typeDynPanel.add(buildTaxCard(),         DocumentType.TAX_DECLARATION.name());

        countryCombo.addActionListener(e -> {
            Country sel = (Country) countryCombo.getSelectedItem();
            if (sel != null) countryCardLayout.show(countryDynPanel, sel.name());
        });

        typeCombo.addActionListener(e -> {
            DocumentType sel = (DocumentType) typeCombo.getSelectedItem();
            if (sel != null) typeCardLayout.show(typeDynPanel, sel.name());
        });

        JButton createBtn = new JButton("Create Document");
        createBtn.addActionListener(e -> onCreateClicked());

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 4));
        btnRow.add(createBtn);

        JPanel centerStack = new JPanel();
        centerStack.setLayout(new BoxLayout(centerStack, BoxLayout.Y_AXIS));
        centerStack.add(countryDynPanel);
        centerStack.add(typeDynPanel);

        form.add(commonRow,   BorderLayout.NORTH);
        form.add(centerStack, BorderLayout.CENTER);
        form.add(btnRow,      BorderLayout.SOUTH);
        return form;
    }

    // --- Country metadata card builders ---

    private JPanel buildColombiaCard() {
        colNit        = new JTextField(12);
        colResolucion = new JTextField(12);
        colFecha      = new JTextField(10);
        return makeRow("NIT Empresa:", colNit, "Res. DIAN:", colResolucion, "Fecha AutorizaciÃ³n:", colFecha);
    }

    private JPanel buildMexicoCard() {
        mexRfc     = new JTextField(12);
        mexUuid    = new JTextField(14);
        mexRegimen = new JTextField(12);
        return makeRow("RFC Empresa:", mexRfc, "UUID Fiscal:", mexUuid, "RÃ©gimen Fiscal:", mexRegimen);
    }

    private JPanel buildArgentinaCard() {
        argCuit  = new JTextField(12);
        argTipo  = new JTextField(10);
        argPunto = new JTextField(6);
        return makeRow("CUIT Empresa:", argCuit, "Tipo Comp. AFIP:", argTipo, "Punto de Venta:", argPunto);
    }

    private JPanel buildChileCard() {
        chiRut    = new JTextField(12);
        chiFolio  = new JTextField(10);
        chiCodigo = new JTextField(10);
        return makeRow("RUT Empresa:", chiRut, "Folio SII:", chiFolio, "CÃ³d. AutorizaciÃ³n:", chiCodigo);
    }

    // --- Document type card builders ---

    private JPanel buildInvoiceCard() {
        invoiceNumber = new JTextField(10);
        invoiceVendor = new JTextField(14);
        invoiceAmount = new JTextField(8);
        return makeRow("Invoice #:", invoiceNumber, "Vendor:", invoiceVendor, "Amount:", invoiceAmount);
    }

    private JPanel buildContractCard() {
        contractTitle    = new JTextField(14);
        contractParties  = new JTextField(12);
        contractDuration = new JTextField(5);
        return makeRow("Title:", contractTitle, "Parties:", contractParties, "Duration (mo.):", contractDuration);
    }

    private JPanel buildFinancialCard() {
        reportPeriod     = new JTextField(10);
        reportCurrency   = new JTextField(6);
        reportDepartment = new JTextField(12);
        return makeRow("Period:", reportPeriod, "Currency:", reportCurrency, "Department:", reportDepartment);
    }

    private JPanel buildCertCard() {
        certOwner      = new JTextField(12);
        certIssuer     = new JTextField(12);
        certValidUntil = new JTextField(10);
        return makeRow("Owner:", certOwner, "Issuer:", certIssuer, "Valid Until:", certValidUntil);
    }

    private JPanel buildTaxCard() {
        taxYear       = new JTextField(6);
        taxId         = new JTextField(12);
        taxFilingType = new JTextField(10);
        return makeRow("Tax Year:", taxYear, "Tax ID:", taxId, "Filing Type:", taxFilingType);
    }

    private JPanel makeRow(String l1, JTextField f1, String l2, JTextField f2, String l3, JTextField f3) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        p.add(new JLabel(l1)); p.add(f1);
        p.add(new JLabel(l2)); p.add(f2);
        p.add(new JLabel(l3)); p.add(f3);
        return p;
    }

    private JPanel buildListPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Created Documents"));
        tableModel = new DefaultTableModel(new String[]{"ID", "Type", "Country", "Format"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(22);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    // Reads all form fields, assembles the Document with its CountryMetadata, stores it and notifies the process panel
    private void onCreateClicked() {
        DocumentType   type    = (DocumentType)   typeCombo.getSelectedItem();
        Country        country = (Country)         countryCombo.getSelectedItem();
        DocumentFormat format  = (DocumentFormat)  formatCombo.getSelectedItem();

        String content = buildContent(type);
        String docId   = String.format("DOC-%03d", ID_COUNTER.getAndIncrement());

        Document doc = new Document(docId, country, type, format, content);
        populateTypeMetadata(doc, type);
        populateCountryMetadata(doc.getCountryMetadata(), country);

        documentStore.add(doc);
        tableModel.addRow(new Object[]{docId, type, country, format});
        clearTypeFields(type);
        clearCountryFields(country);
        onDocumentCreated.run();
    }

    // Returns a non-empty content string if the primary identifying field is filled;
    // an empty string causes the validator in DocumentProcessor to reject the document
    private String buildContent(DocumentType type) {
        switch (type) {
            case INVOICE:
                if (invoiceNumber.getText().trim().isEmpty()) return "";
                return "Invoice: " + invoiceNumber.getText()
                     + " | Vendor: " + invoiceVendor.getText()
                     + " | Amount: " + invoiceAmount.getText();
            case CONTRACT:
                if (contractTitle.getText().trim().isEmpty()) return "";
                return "Contract: " + contractTitle.getText()
                     + " | Parties: " + contractParties.getText()
                     + " | Duration: " + contractDuration.getText() + " months";
            case FINANCIAL_REPORT:
                if (reportPeriod.getText().trim().isEmpty()) return "";
                return "Period: " + reportPeriod.getText()
                     + " | Currency: " + reportCurrency.getText()
                     + " | Dept: " + reportDepartment.getText();
            case DIGITAL_CERTIFICATE:
                if (certOwner.getText().trim().isEmpty()) return "";
                return "Owner: " + certOwner.getText()
                     + " | Issuer: " + certIssuer.getText()
                     + " | Valid Until: " + certValidUntil.getText();
            case TAX_DECLARATION:
                if (taxYear.getText().trim().isEmpty()) return "";
                return "Tax Year: " + taxYear.getText()
                     + " | Tax ID: " + taxId.getText()
                     + " | Filing: " + taxFilingType.getText();
            default:
                return "Document content";
        }
    }

    private void populateTypeMetadata(Document doc, DocumentType type) {
        switch (type) {
            case INVOICE:
                doc.addMetadata("invoiceNumber", invoiceNumber.getText());
                doc.addMetadata("vendor",        invoiceVendor.getText());
                doc.addMetadata("amount",        invoiceAmount.getText());
                break;
            case CONTRACT:
                doc.addMetadata("title",    contractTitle.getText());
                doc.addMetadata("parties",  contractParties.getText());
                doc.addMetadata("duration", contractDuration.getText());
                break;
            case FINANCIAL_REPORT:
                doc.addMetadata("period",     reportPeriod.getText());
                doc.addMetadata("currency",   reportCurrency.getText());
                doc.addMetadata("department", reportDepartment.getText());
                break;
            case DIGITAL_CERTIFICATE:
                doc.addMetadata("owner",      certOwner.getText());
                doc.addMetadata("issuer",     certIssuer.getText());
                doc.addMetadata("validUntil", certValidUntil.getText());
                break;
            case TAX_DECLARATION:
                doc.addMetadata("taxYear",    taxYear.getText());
                doc.addMetadata("taxId",      taxId.getText());
                doc.addMetadata("filingType", taxFilingType.getText());
                break;
        }
    }

    private void populateCountryMetadata(CountryMetadata meta, Country country) {
        switch (country) {
            case COLOMBIA:
                meta.set("nitEmpresa",        colNit.getText());
                meta.set("resolucionDIAN",    colResolucion.getText());
                meta.set("fechaAutorizacion", colFecha.getText());
                break;
            case MEXICO:
                meta.set("rfcEmpresa",    mexRfc.getText());
                meta.set("uuidFiscal",    mexUuid.getText());
                meta.set("regimenFiscal", mexRegimen.getText());
                break;
            case ARGENTINA:
                meta.set("cuitEmpresa",         argCuit.getText());
                meta.set("tipoComprobanteAFIP", argTipo.getText());
                meta.set("puntoVenta",          argPunto.getText());
                break;
            case CHILE:
                meta.set("rutEmpresa",        chiRut.getText());
                meta.set("folioSII",          chiFolio.getText());
                meta.set("codigoAutorizacion", chiCodigo.getText());
                break;
        }
    }

    private void clearTypeFields(DocumentType type) {
        switch (type) {
            case INVOICE:
                invoiceNumber.setText(""); invoiceVendor.setText(""); invoiceAmount.setText("");
                break;
            case CONTRACT:
                contractTitle.setText(""); contractParties.setText(""); contractDuration.setText("");
                break;
            case FINANCIAL_REPORT:
                reportPeriod.setText(""); reportCurrency.setText(""); reportDepartment.setText("");
                break;
            case DIGITAL_CERTIFICATE:
                certOwner.setText(""); certIssuer.setText(""); certValidUntil.setText("");
                break;
            case TAX_DECLARATION:
                taxYear.setText(""); taxId.setText(""); taxFilingType.setText("");
                break;
        }
    }

    private void clearCountryFields(Country country) {
        switch (country) {
            case COLOMBIA:
                colNit.setText(""); colResolucion.setText(""); colFecha.setText("");
                break;
            case MEXICO:
                mexRfc.setText(""); mexUuid.setText(""); mexRegimen.setText("");
                break;
            case ARGENTINA:
                argCuit.setText(""); argTipo.setText(""); argPunto.setText("");
                break;
            case CHILE:
                chiRut.setText(""); chiFolio.setText(""); chiCodigo.setText("");
                break;
        }
    }
}
