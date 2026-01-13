package com.lk.library.library.service;

import com.lk.library.library.entity.Book;
import com.lk.library.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Book Service Unit Tests")
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        book1 = new Book("Clean Code", "Robert Martin", 2008, 45.99);
        book1.setId(1L);

        book2 = new Book("Effective Java", "Joshua Bloch", 2018, 55.50);
        book2.setId(2L);
    }

    @Test
    void saveBook_Success() {
        // Arrange
        when(bookRepository.save(any(Book.class))).thenReturn(book1);

        // Act
        Book savedBook = bookService.saveBook(book1);

        // Assert
        assertNotNull(savedBook);
        assertEquals("Clean Code", savedBook.getTitle());
        assertEquals("Robert Martin", savedBook.getAuthor());

        // Verify
        verify(bookRepository, times(1)).save(book1);
    }

    @Test
    void getAllBooks_Success() {
        // Arrange
        List<Book> books = Arrays.asList(book1, book2);
        when(bookRepository.findAll()).thenReturn(books);

        // Act
        List<Book> result = bookService.getAllBooks();

        // Assert
        assertEquals(2, result.size());
        assertEquals("Clean Code", result.get(0).getTitle());

        // Verify
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    void getBookById_Found() {
        // Arrange
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book1));

        // Act
        Optional<Book> result = bookService.getBookById(1L);

        // Assert
        assertTrue(result.isPresent());
        assertEquals("Clean Code", result.get().getTitle());

        // Verify
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void getBookById_NotFound() {
        // Arrange
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Optional<Book> result = bookService.getBookById(99L);

        // Assert
        assertFalse(result.isPresent());

        // Verify
        verify(bookRepository, times(1)).findById(99L);
    }

    @Test
    void updateBook_Success() {
        // Arrange
        Book updatedBook = new Book("Clean Code Revised", "Robert Martin", 2020, 49.99);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book1));
        when(bookRepository.save(any(Book.class))).thenReturn(updatedBook);

        // Act
        Book result = bookService.updateBook(1L, updatedBook);

        // Assert
        assertEquals("Clean Code Revised", result.getTitle());
        assertEquals(2020, result.getPublicationYear());
        assertEquals(49.99, result.getPrice());

        // Verify
        verify(bookRepository, times(1)).findById(1L);
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    void updateBook_NotFound() {
        // Arrange
        Book updatedBook = new Book("Clean Code Revised", "Robert Martin", 2020, 49.99);

        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            bookService.updateBook(99L, updatedBook);
        });

        // Verify
        verify(bookRepository, times(1)).findById(99L);
        verify(bookRepository, never()).save(any(Book.class));
    }

    @Test
    void deleteBook_Success() {
        // Arrange - doNothing is default for void methods

        // Act
        bookService.deleteBook(1L);

        // Assert & Verify
        verify(bookRepository, times(1)).deleteById(1L);
    }

    @Test
    void getBooksByAuthor_Success() {
        // Arrange
        List<Book> books = Arrays.asList(book1);
        when(bookRepository.findByAuthor("Robert Martin")).thenReturn(books);

        // Act
        List<Book> result = bookService.getBooksByAuthor("Robert Martin");

        // Assert
        assertEquals(1, result.size());
        assertEquals("Robert Martin", result.get(0).getAuthor());

        // Verify
        verify(bookRepository, times(1)).findByAuthor("Robert Martin");
    }

    @Test
    void existsByTitleAndAuthor_Exists() {
        // Arrange
        when(bookRepository.findByTitleAndAuthor("Clean Code", "Robert Martin"))
                .thenReturn(Optional.of(book1));

        // Act
        boolean exists = bookService.existsByTitleAndAuthor("Clean Code", "Robert Martin");

        // Assert
        assertTrue(exists);

        // Verify
        verify(bookRepository, times(1))
                .findByTitleAndAuthor("Clean Code", "Robert Martin");
    }

    @Test
    void existsByTitleAndAuthor_NotExists() {
        // Arrange
        when(bookRepository.findByTitleAndAuthor("Unknown Book", "Unknown Author"))
                .thenReturn(Optional.empty());

        // Act
        boolean exists = bookService.existsByTitleAndAuthor("Unknown Book", "Unknown Author");

        // Assert
        assertFalse(exists);

        // Verify
        verify(bookRepository, times(1))
                .findByTitleAndAuthor("Unknown Book", "Unknown Author");
    }

}