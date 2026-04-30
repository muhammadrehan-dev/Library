package com.mycompany.library;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileDatabase {

    // books.txt will be created in your project root folder
    private static final String FILE_PATH = "books.txt";

    // ── Load all books from books.txt ──────────────────────────────────────────
    public static List<Book> loadBooks() {
        List<Book> books = new ArrayList<>();
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return books; // return empty list if file not found yet
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    books.add(Book.fromFileString(line));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading books: " + e.getMessage());
        }

        return books;
    }

    // ── Save all books to books.txt (overwrites the whole file) ───────────────
    public static void saveBooks(List<Book> books) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Book book : books) {
                writer.write(book.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    // ── Add a single book ──────────────────────────────────────────────────────
    public static void addBook(Book book) {
        List<Book> books = loadBooks();
        book = new Book(generateId(books), book.getTitle(), book.getAuthor(),
                        book.getGenre(), book.isAvailable());
        books.add(book);
        saveBooks(books);
    }

    // ── Delete a book by ID ────────────────────────────────────────────────────
    public static void deleteBook(int id) {
        List<Book> books = loadBooks();
        books.removeIf(b -> b.getId() == id);
        saveBooks(books);
    }

    // ── Update a book ──────────────────────────────────────────────────────────
    public static void updateBook(Book updated) {
        List<Book> books = loadBooks();
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == updated.getId()) {
                books.set(i, updated);
                break;
            }
        }
        saveBooks(books);
    }

    // ── Search books by title or author ───────────────────────────────────────
    public static List<Book> searchBooks(String keyword) {
        List<Book> result = new ArrayList<>();
        String kw = keyword.toLowerCase();
        for (Book b : loadBooks()) {
            if (b.getTitle().toLowerCase().contains(kw) ||
                b.getAuthor().toLowerCase().contains(kw)) {
                result.add(b);
            }
        }
        return result;
    }

    // ── Generate a new unique ID ───────────────────────────────────────────────
    private static int generateId(List<Book> books) {
        int maxId = 0;
        for (Book b : books) {
            if (b.getId() > maxId) maxId = b.getId();
        }
        return maxId + 1;
    }
}