package com.curso.app;

import com.curso.app.model.Book;
import com.curso.app.service.LibraryService;

import java.util.List;

/**
 * Aplicación principal - Sistema de Gestión de Biblioteca
 * Día 3: Java + Maven
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("=== Sistema de Gestión de Biblioteca ===");
        System.out.println();
        
        LibraryService library = new LibraryService();
        
        // Añadir libros
        addSampleBooks(library);
        
        // Listar todos los libros
        listAllBooks(library);
        
        // Buscar libros
        searchBooks(library);
        
        // Préstamos
        demonstrateLoanSystem(library);
        
        // Estadísticas
        showStatistics(library);
        
        System.out.println();
        System.out.println("=== Fin de la demostración ===");
    }
    
    private static void addSampleBooks(LibraryService library) {
        System.out.println("--- Añadiendo libros a la biblioteca ---");
        
        library.addBook(new Book("978-0134685991", "Effective Java", "Joshua Bloch", 2018));
        library.addBook(new Book("978-0596009205", "Head First Design Patterns", "Eric Freeman", 2004));
        library.addBook(new Book("978-0132350884", "Clean Code", "Robert C. Martin", 2008));
        library.addBook(new Book("978-0201633610", "Design Patterns", "Gang of Four", 1994));
        library.addBook(new Book("978-0135957059", "The Pragmatic Programmer", "Andrew Hunt", 2019));
        
        System.out.println("✓ Libros añadidos exitosamente");
        System.out.println();
    }
    
    private static void listAllBooks(LibraryService library) {
        System.out.println("--- Catálogo Completo ---");
        List<Book> books = library.getAllBooks();
        
        for (Book book : books) {
            System.out.printf("%-20s | %-40s | %-25s | %d%n",
                book.getIsbn(),
                book.getTitle(),
                book.getAuthor(),
                book.getYear()
            );
        }
        System.out.println();
    }
    
    private static void searchBooks(LibraryService library) {
        System.out.println("--- Búsqueda de Libros ---");
        
        // Buscar por autor
        System.out.println("Libros de 'Martin':");
        List<Book> martinBooks = library.findBooksByAuthor("Martin");
        martinBooks.forEach(b -> System.out.println("  - " + b.getTitle()));
        
        System.out.println();
        
        // Buscar por título
        System.out.println("Libros con 'Java' en el título:");
        List<Book> javaBooks = library.findBooksByTitle("Java");
        javaBooks.forEach(b -> System.out.println("  - " + b.getTitle()));
        
        System.out.println();
        
        // Buscar por año
        System.out.println("Libros publicados después de 2010:");
        List<Book> recentBooks = library.findBooksAfterYear(2010);
        recentBooks.forEach(b -> System.out.printf("  - %s (%d)%n", b.getTitle(), b.getYear()));
        
        System.out.println();
    }
    
    private static void demonstrateLoanSystem(LibraryService library) {
        System.out.println("--- Sistema de Préstamos ---");
        
        Book effectiveJava = library.findBookByIsbn("978-0134685991");
        Book cleanCode = library.findBookByIsbn("978-0132350884");
        
        if (effectiveJava != null) {
            System.out.println("Prestando: " + effectiveJava.getTitle());
            boolean loaned = library.loanBook(effectiveJava.getIsbn(), "Juan Pérez");
            System.out.println("Préstamo exitoso: " + loaned);
            System.out.println("¿Está disponible? " + effectiveJava.isAvailable());
        }
        
        System.out.println();
        
        if (cleanCode != null) {
            System.out.println("Prestando: " + cleanCode.getTitle());
            boolean loaned = library.loanBook(cleanCode.getIsbn(), "María García");
            System.out.println("Préstamo exitoso: " + loaned);
        }
        
        System.out.println();
        
        // Listar libros prestados
        System.out.println("Libros actualmente prestados:");
        List<Book> loanedBooks = library.getLoanedBooks();
        loanedBooks.forEach(b -> System.out.println("  - " + b.getTitle() + " (prestado a: " + b.getLoanedTo() + ")"));
        
        System.out.println();
        
        // Devolver un libro
        if (effectiveJava != null) {
            System.out.println("Devolviendo: " + effectiveJava.getTitle());
            boolean returned = library.returnBook(effectiveJava.getIsbn());
            System.out.println("Devolución exitosa: " + returned);
            System.out.println("¿Está disponible? " + effectiveJava.isAvailable());
        }
        
        System.out.println();
    }
    
    private static void showStatistics(LibraryService library) {
        System.out.println("--- Estadísticas de la Biblioteca ---");
        System.out.println("Total de libros: " + library.getTotalBooks());
        System.out.println("Libros disponibles: " + library.getAvailableBooks().size());
        System.out.println("Libros prestados: " + library.getLoanedBooks().size());
        
        Book oldest = library.getOldestBook();
        Book newest = library.getNewestBook();
        
        if (oldest != null) {
            System.out.printf("Libro más antiguo: %s (%d)%n", oldest.getTitle(), oldest.getYear());
        }
        if (newest != null) {
            System.out.printf("Libro más reciente: %s (%d)%n", newest.getTitle(), newest.getYear());
        }
    }
}

