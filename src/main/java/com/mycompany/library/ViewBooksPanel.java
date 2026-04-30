package com.mycompany.library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewBooksPanel extends JPanel {

    private JTable table;
    private DefaultTableModel tableModel;

    public ViewBooksPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ── Table columns ─────────────────────────────────────────────────────
        String[] columns = {"ID", "Title", "Author", "Genre", "Available"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false; // make table read-only
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(table);

        // ── Buttons ───────────────────────────────────────────────────────────
        JButton refreshBtn = new JButton("🔄 Refresh");
        JButton deleteBtn  = new JButton("🗑 Delete Selected");
        JButton toggleBtn  = new JButton("✅ Toggle Available");

        styleButton(refreshBtn, new Color(52, 152, 219));
        styleButton(deleteBtn,  new Color(231, 76, 60));
        styleButton(toggleBtn,  new Color(39, 174, 96));

        // Refresh
        refreshBtn.addActionListener(e -> loadBooks());

        // Delete selected row
        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a book to delete.");
                return;
            }
            int id = (int) tableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Delete this book?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                FileDatabase.deleteBook(id);
                loadBooks();
                JOptionPane.showMessageDialog(this, "Book deleted!");
            }
        });

        // Toggle available / not available
        toggleBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a book first.");
                return;
            }
            int id = (int) tableModel.getValueAt(row, 0);
            List<Book> books = FileDatabase.loadBooks();
            for (Book b : books) {
                if (b.getId() == id) {
                    b.setAvailable(!b.isAvailable());
                    FileDatabase.updateBook(b);
                    break;
                }
            }
            loadBooks();
        });

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        btnPanel.add(refreshBtn);
        btnPanel.add(toggleBtn);
        btnPanel.add(deleteBtn);

        add(scrollPane, BorderLayout.CENTER);
        add(btnPanel,   BorderLayout.SOUTH);

        loadBooks(); // load on startup
    }

    // ── Load books from file into table ───────────────────────────────────────
    public void loadBooks() {
        tableModel.setRowCount(0); // clear table
        List<Book> books = FileDatabase.loadBooks();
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

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
    }
}