package com.example.onlinebookstore;

import com.example.onlinebookstore.model.Book;
import com.example.onlinebookstore.service.BookService;
import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class OnlineBookStoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(OnlineBookStoreApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(BookService bookService) {
        return args -> {
            Book book = new Book(
                    null,
                    "Clean Code",
                    "Robert C. Martin",
                    "9780132350884",
                    new BigDecimal("25.99"),
                    "A handbook of agile software craftsmanship",
                    "clean-code.jpg"
            );

            bookService.save(book);

            System.out.println("All books: " + bookService.findAll());
        };
    }
}
