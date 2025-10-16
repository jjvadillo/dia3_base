package com.curso.app.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.assertj.core.api.Assertions.*;

/**
 * Tests para la clase Book
 */
class BookTest {
    
    private Book book;
    
    @BeforeEach
    void setUp() {
        book = new Book("978-0134685991", "Effective Java", "Joshua Bloch", 2018);
    }
    
    @Test
    void testBookCreation() {
        assertThat(book.getIsbn()).isEqualTo("978-0134685991");
        assertThat(book.getTitle()).isEqualTo("Effective Java");
        assertThat(book.getAuthor()).isEqualTo("Joshua Bloch");
        assertThat(book.getYear()).isEqualTo(2018);
        assertThat(book.isAvailable()).isTrue();
    }
    
    @Test
    void testLoanBook() {
        boolean loaned = book.loan("Juan Pérez");
        
        assertThat(loaned).isTrue();
        assertThat(book.isAvailable()).isFalse();
        assertThat(book.getLoanedTo()).isEqualTo("Juan Pérez");
    }
    
    @Test
    void testLoanBookTwice() {
        book.loan("Juan Pérez");
        boolean secondLoan = book.loan("María García");
        
        assertThat(secondLoan).isFalse();
        assertThat(book.getLoanedTo()).isEqualTo("Juan Pérez");
    }
    
    @Test
    void testReturnBook() {
        book.loan("Juan Pérez");
        boolean returned = book.returnBook();
        
        assertThat(returned).isTrue();
        assertThat(book.isAvailable()).isTrue();
        assertThat(book.getLoanedTo()).isNull();
    }
    
    @Test
    void testReturnBookWhenAvailable() {
        boolean returned = book.returnBook();
        
        assertThat(returned).isFalse();
        assertThat(book.isAvailable()).isTrue();
    }
    
    @Test
    void testInvalidIsbn() {
        assertThatThrownBy(() -> new Book("", "Title", "Author", 2020))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("ISBN");
    }
    
    @Test
    void testInvalidTitle() {
        assertThatThrownBy(() -> new Book("123", "", "Author", 2020))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Título");
    }
    
    @Test
    void testInvalidYear() {
        assertThatThrownBy(() -> new Book("123", "Title", "Author", 3000))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Año");
    }
    
    @Test
    void testEquals() {
        Book book2 = new Book("978-0134685991", "Different Title", "Different Author", 2020);
        
        assertThat(book).isEqualTo(book2);
    }
    
    @Test
    void testNotEquals() {
        Book book2 = new Book("978-0000000000", "Effective Java", "Joshua Bloch", 2018);
        
        assertThat(book).isNotEqualTo(book2);
    }
}

