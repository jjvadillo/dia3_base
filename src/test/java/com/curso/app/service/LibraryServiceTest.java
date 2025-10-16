package com.curso.app.service;

import com.curso.app.model.Book;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.assertj.core.api.Assertions.*;

import java.util.List;

/**
 * Tests para LibraryService
 */
class LibraryServiceTest {
    
    private LibraryService library;
    private Book book1;
    private Book book2;
    
    @BeforeEach
    void setUp() {
        library = new LibraryService();
        book1 = new Book("978-0134685991", "Effective Java", "Joshua Bloch", 2018);
        book2 = new Book("978-0132350884", "Clean Code", "Robert C. Martin", 2008);
    }
    
    @Test
    void testAddBook() {
        boolean added = library.addBook(book1);
        
        assertThat(added).isTrue();
        assertThat(library.getTotalBooks()).isEqualTo(1);
    }
    
    @Test
    void testAddDuplicateBook() {
        library.addBook(book1);
        boolean addedAgain = library.addBook(book1);
        
        assertThat(addedAgain).isFalse();
        assertThat(library.getTotalBooks()).isEqualTo(1);
    }
    
    @Test
    void testFindBookByIsbn() {
        library.addBook(book1);
        Book found = library.findBookByIsbn("978-0134685991");
        
        assertThat(found).isNotNull();
        assertThat(found.getTitle()).isEqualTo("Effective Java");
    }
    
    @Test
    void testFindBookByIsbnNotFound() {
        Book found = library.findBookByIsbn("999");
        
        assertThat(found).isNull();
    }
    
    @Test
    void testGetAllBooks() {
        library.addBook(book1);
        library.addBook(book2);
        
        List<Book> books = library.getAllBooks();
        
        assertThat(books).hasSize(2);
    }
    
    @Test
    void testRemoveBook() {
        library.addBook(book1);
        boolean removed = library.removeBook("978-0134685991");
        
        assertThat(removed).isTrue();
        assertThat(library.getTotalBooks()).isEqualTo(0);
    }
    
    @Test
    void testFindBooksByAuthor() {
        library.addBook(book1);
        library.addBook(book2);
        
        List<Book> books = library.findBooksByAuthor("Martin");
        
        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("Clean Code");
    }
    
    @Test
    void testLoanBook() {
        library.addBook(book1);
        boolean loaned = library.loanBook("978-0134685991", "Juan Pérez");
        
        assertThat(loaned).isTrue();
        assertThat(library.getAvailableBooks()).hasSize(0);
        assertThat(library.getLoanedBooks()).hasSize(1);
    }
    
    @Test
    void testReturnBook() {
        library.addBook(book1);
        library.loanBook("978-0134685991", "Juan Pérez");
        boolean returned = library.returnBook("978-0134685991");
        
        assertThat(returned).isTrue();
        assertThat(library.getAvailableBooks()).hasSize(1);
        assertThat(library.getLoanedBooks()).hasSize(0);
    }
}

