package com.lk.library.library.controller;

import com.lk.library.library.entity.Book;
import com.lk.library.library.service.BookService;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.*;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService bookService;

    @Autowired
    private ObjectMapper objectMapper;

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
    void createBook_Success() throws Exception {
        // Arrange
        Book newBook = new Book("New Book", "New Author", 2023, 30.0);
        when(bookService.saveBook(any(Book.class))).thenReturn(newBook);

        // Act & Assert
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newBook)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title", is("New Book")))
                .andExpect(jsonPath("$.author", is("New Author")));

        // Verify
        verify(bookService, times(1)).saveBook(any(Book.class));
    }

    @Test
    void createBook_ValidationFailed() throws Exception {
        // Arrange - Book with invalid data
        Book invalidBook = new Book("", "", null, -10.0);

        // Act & Assert
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidBook)))
                .andExpect(status().isBadRequest());

        // Verify
        verify(bookService, never()).saveBook(any(Book.class));
    }

    @Test
    void getAllBooks_Success() throws Exception {
        // Arrange
        List<Book> books = Arrays.asList(book1, book2);
        when(bookService.getAllBooks()).thenReturn(books);

        // Act & Assert
        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].title", is("Clean Code")))
                .andExpect(jsonPath("$[1].title", is("Effective Java")));

        // Verify
        verify(bookService, times(1)).getAllBooks();
    }

    @Test
    void getBookById_Found() throws Exception {
        // Arrange
        when(bookService.getBookById(1L)).thenReturn(Optional.of(book1));

        // Act & Assert
        mockMvc.perform(get("/api/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.title", is("Clean Code")));

        // Verify
        verify(bookService, times(1)).getBookById(1L);
    }

    @Test
    void getBookById_NotFound() throws Exception {
        // Arrange
        when(bookService.getBookById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        mockMvc.perform(get("/api/books/99"))
                .andExpect(status().isNotFound());

        // Verify
        verify(bookService, times(1)).getBookById(99L);
    }

    @Test
    void updateBook_Success() throws Exception {
        // Arrange
        Book updatedBook = new Book("Updated Title", "Updated Author", 2023, 60.0);
        when(bookService.updateBook(eq(1L), any(Book.class))).thenReturn(updatedBook);

        // Act & Assert
        mockMvc.perform(put("/api/books/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedBook)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title", is("Updated Title")));

        // Verify
        verify(bookService, times(1)).updateBook(eq(1L), any(Book.class));
    }

    @Test
    void deleteBook_Success() throws Exception {
        // Act & Assert
        mockMvc.perform(delete("/api/books/1"))
                .andExpect(status().isNoContent());

        // Verify
        verify(bookService, times(1)).deleteBook(1L);
    }

    @Test
    void getBooksByAuthor_Success() throws Exception {
        // Arrange
        List<Book> books = Arrays.asList(book1);
        when(bookService.getBooksByAuthor("Robert Martin")).thenReturn(books);

        // Act & Assert
        mockMvc.perform(get("/api/books/author/Robert Martin"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].author", is("Robert Martin")));

        // Verify
        verify(bookService, times(1)).getBooksByAuthor("Robert Martin");
    }

}