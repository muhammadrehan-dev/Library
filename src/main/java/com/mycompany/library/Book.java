package com.mycompany.library;

public class Book {

    private int id;
    private String title;
    private String author;
    private String genre;
    private boolean available;

    public Book(int id, String title, String author, String genre, boolean available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.available = available;
    }

    // Getters
    public int getId()          { return id; }
    public String getTitle()    { return title; }
    public String getAuthor()   { return author; }
    public String getGenre()    { return genre; }
    public boolean isAvailable(){ return available; }

    // Setters
    public void setTitle(String title)       { this.title = title; }
    public void setAuthor(String author)     { this.author = author; }
    public void setGenre(String genre)       { this.genre = genre; }
    public void setAvailable(boolean available){ this.available = available; }

    // Convert book to one line in books.txt
    // Format: id,title,author,genre,available
    public String toFileString() {
        return id + "," + title + "," + author + "," + genre + "," + available;
    }

    // Create a Book object from one line of books.txt
    public static Book fromFileString(String line) {
        String[] parts = line.split(",", 5);
        int id           = Integer.parseInt(parts[0].trim());
        String title     = parts[1].trim();
        String author    = parts[2].trim();
        String genre     = parts[3].trim();
        boolean available= Boolean.parseBoolean(parts[4].trim());
        return new Book(id, title, author, genre, available);
    }
}