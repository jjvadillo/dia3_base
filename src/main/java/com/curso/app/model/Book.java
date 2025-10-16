package com.curso.app.model;

/**
 * Representa un libro en la biblioteca
 */
public class Book {
    
    private String isbn;
    private String title;
    private String author;
    private int year;
    private boolean available;
    private String loanedTo;
    
    /**
     * Constructor completo
     */
    public Book(String isbn, String title, String author, int year) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN no puede estar vacío");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Título no puede estar vacío");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Autor no puede estar vacío");
        }
        if (year < 1000 || year > 2100) {
            throw new IllegalArgumentException("Año inválido");
        }
        
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
        this.loanedTo = null;
    }
    
    // Getters
    
    public String getIsbn() {
        return isbn;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public int getYear() {
        return year;
    }
    
    public boolean isAvailable() {
        return available;
    }
    
    public String getLoanedTo() {
        return loanedTo;
    }
    
    // Setters
    
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Título no puede estar vacío");
        }
        this.title = title;
    }
    
    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Autor no puede estar vacío");
        }
        this.author = author;
    }
    
    public void setYear(int year) {
        if (year < 1000 || year > 2100) {
            throw new IllegalArgumentException("Año inválido");
        }
        this.year = year;
    }
    
    // Métodos de negocio
    
    /**
     * Presta el libro a una persona
     * @param personName nombre de la persona
     * @return true si se prestó, false si no estaba disponible
     */
    public boolean loan(String personName) {
        if (!available) {
            return false;
        }
        if (personName == null || personName.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre de persona no puede estar vacío");
        }
        this.available = false;
        this.loanedTo = personName;
        return true;
    }
    
    /**
     * Devuelve el libro
     * @return true si se devolvió, false si ya estaba disponible
     */
    public boolean returnBook() {
        if (available) {
            return false;
        }
        this.available = true;
        this.loanedTo = null;
        return true;
    }
    
    /**
     * Verifica si el libro es antiguo (más de 20 años)
     * @return true si es antiguo
     */
    public boolean isOld() {
        int currentYear = java.time.Year.now().getValue();
        return (currentYear - year) > 20;
    }
    
    /**
     * Verifica si el libro es reciente (menos de 5 años)
     * @return true si es reciente
     */
    public boolean isRecent() {
        int currentYear = java.time.Year.now().getValue();
        return (currentYear - year) <= 5;
    }
    
    @Override
    public String toString() {
        return String.format("Book[isbn=%s, title=%s, author=%s, year=%d, available=%s]",
            isbn, title, author, year, available);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return isbn.equals(book.isbn);
    }
    
    @Override
    public int hashCode() {
        return isbn.hashCode();
    }
}

