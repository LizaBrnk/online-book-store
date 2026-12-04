package com.example.onlinebookstore.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import com.example.onlinebookstore.model.Book;
import com.example.onlinebookstore.repository.impl.BookRepositoryImpl;
import java.math.BigDecimal;
import java.util.List;
import com.example.onlinebookstore.service.impl.BookServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

@DataJpaTest
@Import({
        BookRepositoryImpl.class,
        BookServiceImpl.class
})
class BookRepositoryTest {
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @BeforeEach
    void clearDatabase() {
        jdbcTemplate.update("DELETE FROM books");
    }

    @Test
    void save_shouldSaveBook() {
        Book book = new Book(
                null,
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                new BigDecimal("25.99"),
                "A handbook of agile software craftsmanship",
                "clean-code.jpg"
        );

        Book savedBook = bookRepository.save(book);

        assertNotNull(savedBook.getId());
        assertEquals("Clean Code", savedBook.getTitle());
    }

    @Test
    void findAll_shouldReturnAllBooks() {
        Book book = new Book(
                null,
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                new BigDecimal("25.99"),
                "A handbook of agile software craftsmanship",
                "clean-code.jpg"
        );

        bookRepository.save(book);

        List<Book> books = bookRepository.findAll();

        assertEquals(1, books.size());
        assertEquals("Clean Code", books.get(0).getTitle());
    }
}
