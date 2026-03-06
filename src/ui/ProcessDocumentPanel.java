package ui;

import document.Document;
import factory.DocumentProcessorFactory;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ProcessDocumentPanel extends JPanel {

    private final List<Document>      documentStore;
    private       DefaultTableModel   tableModel;
    private       JTextPane           logPane;
    private       StyledDocument      logDoc;

    private Style baseStyle, passStyle, failStyle, infoStyle, headerStyle;

    private JButton processSelectedBtn, processAllBtn;

    public ProcessDocumentPanel(List<Document> documentStore) {
        this.documentStore = documentStore;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(buildQueuePanel(), BorderLayout.CENTER);
        add(buildLogPanel(),   BorderLayout.SOUTH);
        initStyles();
    }

    // Builds the document queue table with checkbox selection and action buttons
    private JPanel buildQueuePanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Document Queue"));

        String[] cols = {"", "ID", "Type", "Country", "Format"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public Class<?> getColumnClass(int col) {
                return col == 0 ? Boolean.class : String.class;
            }
            @Override
            public boolean isCellEditable(int row, int col) { return col == 0; }
        };

        JTable table = new JTable(tableModel);
        table.setRowHeight(22);
        table.getColumnModel().getColumn(0).setMaxWidth(30);
        table.getColumnModel().getColumn(0).setMinWidth(30);

        processSelectedBtn = new JButton("Process Selected");
        processAllBtn      = new JButton("Process All");
        JButton selectAllBtn   = new JButton("Select All");
        JButton deselectAllBtn = new JButton("Deselect All");
        JButton clearLogBtn    = new JButton("Clear Log");

        processSelectedBtn.addActionListener(e -> processSelected());
        processAllBtn.addActionListener(     e -> processAll());
        selectAllBtn.addActionListener(      e -> setAllSelected(true));
        deselectAllBtn.addActionListener(    e -> setAllSelected(false));
        clearLogBtn.addActionListener(       e -> clearLog());

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        btnRow.add(processSelectedBtn);
        btnRow.add(processAllBtn);
        btnRow.add(selectAllBtn);
        btnRow.add(deselectAllBtn);
        btnRow.add(clearLogBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnRow, BorderLayout.SOUTH);
        return panel;
    }

    // Builds the styled log panel that displays processing output as coloured lines
    private JPanel buildLogPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Processing Log"));
        panel.setPreferredSize(new Dimension(0, 270));

        logPane = new JTextPane();
        logPane.setEditable(false);
        logPane.setBackground(new Color(20, 20, 20));
        logDoc = logPane.getStyledDocument();

        panel.add(new JScrollPane(logPane), BorderLayout.CENTER);
        return panel;
    }

    private void initStyles() {
        Style def = StyleContext.getDefaultStyleContext().getStyle(StyleContext.DEFAULT_STYLE);

        baseStyle = logDoc.addStyle("base", def);
        StyleConstants.setFontFamily(baseStyle, Font.MONOSPACED);
        StyleConstants.setFontSize(baseStyle, 12);
        StyleConstants.setForeground(baseStyle, new Color(190, 190, 190));

        passStyle = logDoc.addStyle("pass", baseStyle);
        StyleConstants.setForeground(passStyle, new Color(80, 215, 80));
        StyleConstants.setBold(passStyle, true);

        failStyle = logDoc.addStyle("fail", baseStyle);
        StyleConstants.setForeground(failStyle, new Color(215, 75, 75));
        StyleConstants.setBold(failStyle, true);

        infoStyle = logDoc.addStyle("info", baseStyle);
        StyleConstants.setForeground(infoStyle, new Color(140, 170, 215));

        headerStyle = logDoc.addStyle("header", baseStyle);
        StyleConstants.setForeground(headerStyle, new Color(215, 175, 55));
        StyleConstants.setBold(headerStyle, true);
    }

    // Rebuilds the queue table from the current documentStore; called whenever a new document is created
    public void refreshTable() {
        tableModel.setRowCount(0);
        for (Document doc : documentStore) {
            tableModel.addRow(new Object[]{
                Boolean.FALSE,
                doc.getId(),
                doc.getType().name(),
                doc.getCountry(),
                doc.getFormat().name()
            });
        }
    }

    private void setAllSelected(boolean value) {
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            tableModel.setValueAt(value, i, 0);
        }
    }

    private List<Document> getSelectedDocuments() {
        List<Document> result = new ArrayList<>();
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            if (Boolean.TRUE.equals(tableModel.getValueAt(i, 0))) {
                result.add(documentStore.get(i));
            }
        }
        return result;
    }

    private void processSelected() {
        List<Document> selected = getSelectedDocuments();
        if (selected.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No documents selected.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        runBatch(selected);
    }

    private void processAll() {
        if (documentStore.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No documents in the queue.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        runBatch(new ArrayList<>(documentStore));
    }

    // Runs batch processing on a background thread (SwingWorker), captures each processor's stdout,
    // and streams log lines to the styled log panel with artificial delays to simulate live output
    private void runBatch(List<Document> docs) {
        setButtonsEnabled(false);

        SwingWorker<Void, String> worker = new SwingWorker<Void, String>() {

            @Override
            protected Void doInBackground() throws Exception {
                int passed = 0, failed = 0;
                publish("HEAD:--- Batch started  |  " + docs.size() + " document(s) ---");
                Thread.sleep(250);

                PrintStream originalOut = System.out;

                for (Document doc : docs) {
                    publish("HEAD:[" + ts() + "]  " + doc.getId() + "  (" + doc.getType() + ")");
                    Thread.sleep(300);

                    ByteArrayOutputStream buf = new ByteArrayOutputStream();
                    System.setOut(new PrintStream(buf));
                    // Select the factory based on the document's country, then delegate to the type-specific processor
                    boolean ok;
                    try {
                        ok = DocumentProcessorFactory.forCountry(doc.getCountry()).processDocument(doc);
                    } finally {
                        System.setOut(originalOut);
                    }

                    for (String line : buf.toString().split("\\r?\\n")) {
                        String trimmed = line.trim();
                        if (!trimmed.isEmpty()) {
                            publish("INFO:  " + trimmed);
                            Thread.sleep(100);
                        }
                    }

                    if (ok) {
                        publish("PASS:  [PASS]  " + doc.getId() + " processed successfully.");
                        passed++;
                    } else {
                        publish("FAIL:  [FAIL]  " + doc.getId() + " failed validation (empty content).");
                        failed++;
                    }
                    Thread.sleep(200);
                }

                publish("HEAD:--- Batch complete  |  Passed: " + passed + "   Failed: " + failed + " ---");
                return null;
            }

            @Override
            protected void process(List<String> chunks) {
                for (String chunk : chunks) {
                    int sep   = chunk.indexOf(':');
                    String tag = chunk.substring(0, sep);
                    String msg = chunk.substring(sep + 1);
                    Style style;
                    switch (tag) {
                        case "PASS": style = passStyle;   break;
                        case "FAIL": style = failStyle;   break;
                        case "HEAD": style = headerStyle; break;
                        default:     style = infoStyle;   break;
                    }
                    append(msg, style);
                }
            }

            @Override
            protected void done() {
                setButtonsEnabled(true);
                append("", baseStyle);
            }
        };

        worker.execute();
    }

    private void append(String text, Style style) {
        try {
            logDoc.insertString(logDoc.getLength(), text + "\n", style);
            logPane.setCaretPosition(logDoc.getLength());
        } catch (BadLocationException ignored) {}
    }

    private void clearLog() {
        try {
            logDoc.remove(0, logDoc.getLength());
        } catch (BadLocationException ignored) {}
    }

    private void setButtonsEnabled(boolean enabled) {
        processSelectedBtn.setEnabled(enabled);
        processAllBtn.setEnabled(enabled);
    }

    private String ts() {
        return new SimpleDateFormat("HH:mm:ss").format(new Date());
    }
}
