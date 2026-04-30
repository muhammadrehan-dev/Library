package com.mycompany.library;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Library Management System");
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center on screen

        // ── Tabbed Pane ───────────────────────────────────────────────────────
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Arial", Font.BOLD, 13));

        ViewBooksPanel viewPanel   = new ViewBooksPanel();
        AddBookPanel   addPanel    = new AddBookPanel(viewPanel);
        SearchBookPanel searchPanel= new SearchBookPanel();

        tabs.addTab("📚  View Books",   viewPanel);
        tabs.addTab("➕  Add Book",     addPanel);
        tabs.addTab("🔍  Search Book",  searchPanel);

        // ── Header label ──────────────────────────────────────────────────────
        JLabel header = new JLabel("  Library Management System", SwingConstants.LEFT);
        header.setFont(new Font("Arial", Font.BOLD, 18));
        header.setForeground(Color.WHITE);
        header.setOpaque(true);
        header.setBackground(new Color(33, 97, 140));
        header.setPreferredSize(new Dimension(800, 45));

        // ── Layout ────────────────────────────────────────────────────────────
        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(tabs,   BorderLayout.CENTER);

        setVisible(true);
    }
}