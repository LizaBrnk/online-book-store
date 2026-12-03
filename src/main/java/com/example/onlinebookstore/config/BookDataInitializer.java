package com.example.onlinebookstore.config;

import com.example.onlinebookstore.model.Book;
import com.example.onlinebookstore.service.BookService;
import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BookDataInitializer implements CommandLineRunner {
    private final BookService bookService;

    public BookDataInitializer(BookService bookService) {
        this.bookService = bookService;
    }

    @Override
    public void run(String... args) {
        Book book = new Book(
                null,
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                new BigDecimal("25.99"),
                "A handbook of agile software craftsmanship",
                "clean-code.jpg"
        );

        Book savedBook = bookService.save(book);

        System.out.println("Saved book: " + savedBook.getTitle());
        System.out.println("All books: " + bookService.findAll());
    }
}
