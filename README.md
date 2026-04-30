# 📚 Library Management System

A simple desktop **Library Management System** built with **Java Swing** and **Maven**.  
Data is stored in a plain `books.txt` file — no database server required.

---

## 🖥️ Built With

- **Java 11+**
- **Java Swing** (GUI)
- **Maven** (build tool)
- **NetBeans IDE**
- **books.txt** (flat file database)

---

## ✨ Features

- View all books in a table
- Add new books (Title, Author, Genre, Availability)
- Delete a book with confirmation
- Toggle book availability (Available / Borrowed)
- Search books by title or author
- Data auto-saved to `books.txt` on every change

---

## 📁 Project Structure

```
library/
├── books.txt                          # Flat file database
├── pom.xml                            # Maven config
└── src/
    └── main/
        └── java/
            └── com/
                └── mycompany/
                    └── library/
                        ├── Library.java           # Entry point
                        ├── Book.java              # Data model
                        ├── FileDatabase.java      # File read/write
                        ├── MainFrame.java         # Main JFrame window
                        ├── AddBookPanel.java      # Add Book tab
                        ├── ViewBooksPanel.java    # View Books tab
                        └── SearchBookPanel.java   # Search tab
```

---

## 🚀 How to Run

### Option 1 — NetBeans
1. Open the project in NetBeans
2. Right-click `Library.java` → **Run File**

### Option 2 — Run the JAR
```bash
java -jar LibraryApp.jar
```

### Option 3 — Build from source with Maven
```bash
mvn clean package
java -jar target/LibraryApp.jar
```

---

## 📦 How to Build a Standalone JAR

The `pom.xml` uses the **Maven Shade Plugin** to bundle everything into one fat JAR.

```bash
mvn clean package
```

Output: `target/LibraryApp.jar`

Works on both **Windows** and **Linux** — just needs Java installed.

---

## 🗂️ books.txt Format

Each line is one book record in CSV format:

```
id,title,author,genre,available
```

Example:

```
1,White Nights,Fyodor Dostoevsky,Fiction,true
2,1984,George Orwell,Dystopia,true
3,Jannat Kay Patay,Nimra Ahmed,Urdu Novel,true
```

The file is created automatically the first time you add a book.

---

## 🧠 OOP Concepts Used

| Concept | Where Applied |
|---|---|
| Encapsulation | `Book.java` — private fields with getters/setters |
| Abstraction | `FileDatabase.java` — hides all file I/O from UI |
| Inheritance | All panels extend `JPanel`, `MainFrame` extends `JFrame` |
| Modularity | Each class has one single responsibility |


---

## 📋 Requirements

- Java 11 or higher
- Maven 3.x (for building from source)

---

## 📄 License

This project was made for academic purposes as part of a Java OOP course assignment.
