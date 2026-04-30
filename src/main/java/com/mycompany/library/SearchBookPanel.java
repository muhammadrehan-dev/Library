package com.mycompany.library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SearchBookPanel extends JPanel {

    private JTextField   searchField;
    private JTable       table;
    private DefaultTableModel tableModel;

    public SearchBookPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ── Search bar at the top ─────────────────────────────────────────────
        searchField = new JTextField(25);
        searchField.setFont(new Font("Arial", Font.PLAIN, 13));

        JButton searchBtn = new JButton("🔍 Search");
        searchBtn.setBackground(new Color(52, 152, 219));
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFont(new Font("Arial", Font.BOLD, 13));
        searchBtn.setFocusPainted(false);

        JButton showAllBtn = new JButton("📋 Show All");
        showAllBtn.setBackground(new Color(127, 140, 141));
        showAllBtn.setForeground(Color.WHITE);
        showAllBtn.setFont(new Font("Arial", Font.BOLD, 13));
        showAllBtn.setFocusPainted(false);

        JLabel searchLabel = new JLabel("Search (Title / Author): ");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 13));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        topPanel.add(searchLabel);
        topPanel.add(searchField);
        topPanel.add(searchBtn);
        topPanel.add(showAllBtn);

        // ── Results table ─────────────────────────────────────────────────────
        String[] columns = {"ID", "Title", "Author", "Genre", "Available"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };

        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(table);

        // ── Status label ──────────────────────────────────────────────────────
        JLabel statusLabel = new JLabel("  Enter a keyword and press Search.");
        statusLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        statusLabel.setForeground(Color.GRAY);

        // ── Actions ───────────────────────────────────────────────────────────
        searchBtn.addActionListener(e -> {
            String kw = searchField.getText().trim();
            if (kw.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a search keyword.");
                return;
            }
            List<Book> results = FileDatabase.searchBooks(kw);
            fillTable(results);
            statusLabel.setText("  Found " + results.size() + " result(s) for: \"" + kw + "\"");
        });

        // Allow pressing Enter in search field
        searchField.addActionListener(e -> searchBtn.doClick());

        showAllBtn.addActionListener(e -> {
            searchField.setText("");
            List<Book> all = FileDatabase.loadBooks();
            fillTable(all);
            statusLabel.setText("  Showing all " + all.size() + " book(s).");
        });

        add(topPanel,    BorderLayout.NORTH);
        add(scrollPane,  BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
    }

    // Fill table with a list of books
    private void fillTable(List<Book> books) {
        tableModel.setRowCount(0);
        for (Book b : books) {
            tableModel.addRow(new Object[]{
                b.getId(),
                b.getTitle(),
                b.getAuthor(),
                b.getGenre(),
                b.isAvailable() ? "Yes" : "No"
            });
        }
    }
}