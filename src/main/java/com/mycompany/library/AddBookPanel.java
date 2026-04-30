package com.mycompany.library;

import javax.swing.*;
import java.awt.*;

public class AddBookPanel extends JPanel {

    private JTextField titleField, authorField, genreField;
    private JCheckBox  availableCheck;
    private ViewBooksPanel viewPanel; // reference to refresh table after adding

    public AddBookPanel(ViewBooksPanel viewPanel) {
        this.viewPanel = viewPanel;

        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets  = new Insets(10, 10, 10, 10);
        gbc.fill    = GridBagConstraints.HORIZONTAL;
        gbc.anchor  = GridBagConstraints.WEST;

        // ── Title ─────────────────────────────────────────────────────────────
        titleField = new JTextField(25);
        addRow(gbc, 0, "Book Title :", titleField);

        // ── Author ────────────────────────────────────────────────────────────
        authorField = new JTextField(25);
        addRow(gbc, 1, "Author :", authorField);

        // ── Genre ─────────────────────────────────────────────────────────────
        genreField = new JTextField(25);
        addRow(gbc, 2, "Genre :", genreField);

        // ── Available checkbox ────────────────────────────────────────────────
        availableCheck = new JCheckBox("Available");
        availableCheck.setSelected(true);
        availableCheck.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = 1; gbc.gridy = 3;
        add(availableCheck, gbc);

        // ── Save Button ───────────────────────────────────────────────────────
        JButton saveBtn = new JButton("💾  Save Book");
        saveBtn.setBackground(new Color(39, 174, 96));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Arial", Font.BOLD, 14));
        saveBtn.setFocusPainted(false);
        saveBtn.setPreferredSize(new Dimension(160, 38));

        gbc.gridx = 1; gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(saveBtn, gbc);

        // ── Clear Button ──────────────────────────────────────────────────────
        JButton clearBtn = new JButton("🗑  Clear");
        clearBtn.setBackground(new Color(149, 165, 166));
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setFont(new Font("Arial", Font.BOLD, 14));
        clearBtn.setFocusPainted(false);
        clearBtn.setPreferredSize(new Dimension(160, 38));

        gbc.gridy = 5;
        add(clearBtn, gbc);

        // ── Actions ───────────────────────────────────────────────────────────
        saveBtn.addActionListener(e -> saveBook());
        clearBtn.addActionListener(e -> clearFields());
    }

    private void saveBook() {
        String title  = titleField.getText().trim();
        String author = authorField.getText().trim();
        String genre  = genreField.getText().trim();

        // Validation
        if (title.isEmpty() || author.isEmpty() || genre.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please fill in all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Book newBook = new Book(0, title, author, genre, availableCheck.isSelected());
        FileDatabase.addBook(newBook);

        JOptionPane.showMessageDialog(this, "Book added successfully! ✅");
        clearFields();

        // Refresh the View Books tab automatically
        viewPanel.loadBooks();
    }

    private void clearFields() {
        titleField.setText("");
        authorField.setText("");
        genreField.setText("");
        availableCheck.setSelected(true);
    }

    // Helper: add a label + field row to the grid
    private void addRow(GridBagConstraints gbc, int row, String labelText, JComponent field) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 13));

        gbc.gridx = 0; gbc.gridy = row;
        add(label, gbc);

        gbc.gridx = 1;
        add(field, gbc);
    }
}