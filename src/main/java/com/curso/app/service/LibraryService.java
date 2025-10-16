package com.curso.app.service;

import com.curso.app.model.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para gestión de biblioteca
 */
public class LibraryService {
    
    private List<Book> books;
    
    public LibraryService() {
        this.books = new ArrayList<>();
    }
    
    /**
     * Añade un libro a la biblioteca
     * @param book libro a añadir
     * @return true si se añadió, false si ya existía
     */
    public boolean addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Libro no puede ser null");
        }
        if (findBookByIsbn(book.getIsbn()) != null) {
            return false;
        }
        return books.add(book);
    }
    
    /**
     * Busca un libro por ISBN
     * @param isbn ISBN del libro
     * @return libro encontrado o null
     */
    public Book findBookByIsbn(String isbn) {
        if (isbn == null) {
            return null;
        }
        return books.stream()
            .filter(b -> b.getIsbn().equals(isbn))
            .findFirst()
            .orElse(null);
    }
    
    /**
     * Obtiene todos los libros
     * @return lista de todos los libros
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }
    
    /**
     * Elimina un libro por ISBN
     * @param isbn ISBN del libro
     * @return true si se eliminó, false si no existía
     */
    public boolean removeBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book == null) {
            return false;
        }
        return books.remove(book);
    }
    
    /**
     * Busca libros por autor (búsqueda parcial)
     * @param author autor a buscar
     * @return lista de libros del autor
     */
    public List<Book> findBooksByAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String lowerAuthor = author.toLowerCase();
        return books.stream()
            .filter(b -> b.getAuthor().toLowerCase().contains(lowerAuthor))
            .collect(Collectors.toList());
    }
    
    /**
     * Busca libros por título (búsqueda parcial)
     * @param title título a buscar
     * @return lista de libros con ese título
     */
    public List<Book> findBooksByTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String lowerTitle = title.toLowerCase();
        return books.stream()
            .filter(b -> b.getTitle().toLowerCase().contains(lowerTitle))
            .collect(Collectors.toList());
    }
    
    /**
     * Busca libros publicados después de un año
     * @param year año mínimo
     * @return lista de libros
     */
    public List<Book> findBooksAfterYear(int year) {
        return books.stream()
            .filter(b -> b.getYear() > year)
            .collect(Collectors.toList());
    }
    
    /**
     * Busca libros publicados antes de un año
     * @param year año máximo
     * @return lista de libros
     */
    public List<Book> findBooksBeforeYear(int year) {
        return books.stream()
            .filter(b -> b.getYear() < year)
            .collect(Collectors.toList());
    }
    
    /**
     * Obtiene libros disponibles
     * @return lista de libros disponibles
     */
    public List<Book> getAvailableBooks() {
        return books.stream()
            .filter(Book::isAvailable)
            .collect(Collectors.toList());
    }
    
    /**
     * Obtiene libros prestados
     * @return lista de libros prestados
     */
    public List<Book> getLoanedBooks() {
        return books.stream()
            .filter(b -> !b.isAvailable())
            .collect(Collectors.toList());
    }
    
    /**
     * Presta un libro
     * @param isbn ISBN del libro
     * @param personName nombre de la persona
     * @return true si se prestó exitosamente
     */
    public boolean loanBook(String isbn, String personName) {
        Book book = findBookByIsbn(isbn);
        if (book == null) {
            return false;
        }
        return book.loan(personName);
    }
    
    /**
     * Devuelve un libro
     * @param isbn ISBN del libro
     * @return true si se devolvió exitosamente
     */
    public boolean returnBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book == null) {
            return false;
        }
        return book.returnBook();
    }
    
    /**
     * Obtiene el número total de libros
     * @return cantidad de libros
     */
    public int getTotalBooks() {
        return books.size();
    }
    
    /**
     * Obtiene el libro más antiguo
     * @return libro más antiguo o null
     */
    public Book getOldestBook() {
        return books.stream()
            .min((b1, b2) -> Integer.compare(b1.getYear(), b2.getYear()))
            .orElse(null);
    }
    
    /**
     * Obtiene el libro más reciente
     * @return libro más reciente o null
     */
    public Book getNewestBook() {
        return books.stream()
            .max((b1, b2) -> Integer.compare(b1.getYear(), b2.getYear()))
            .orElse(null);
    }
    
    /**
     * Obtiene libros antiguos (más de 20 años)
     * @return lista de libros antiguos
     */
    public List<Book> getOldBooks() {
        return books.stream()
            .filter(Book::isOld)
            .collect(Collectors.toList());
    }
    
    /**
     * Obtiene libros recientes (menos de 5 años)
     * @return lista de libros recientes
     */
    public List<Book> getRecentBooks() {
        return books.stream()
            .filter(Book::isRecent)
            .collect(Collectors.toList());
    }
}

