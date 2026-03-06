package ui;

import document.Document;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MainWindow extends JFrame {

    private final List<Document> documentStore = new ArrayList<>();

    // Builds the main window, wires the two panels together through the shared document store
    public MainWindow() {
        setTitle("TiredDocs - I'm too tired to think on a better name, teacber, sorry. I hope this name doesn't makes you mad. At this moment of my life I'm just doing whatever");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(960, 720);
        setMinimumSize(new Dimension(820, 620));
        setLocationRelativeTo(null);

        ProcessDocumentPanel processPanel = new ProcessDocumentPanel(documentStore);
        CreateDocumentPanel  createPanel  = new CreateDocumentPanel(documentStore, processPanel::refreshTable);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Create Document",   createPanel);
        tabs.addTab("Process Documents", processPanel);

        add(tabs);
    }
}
