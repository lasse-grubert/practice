package com.practice;


import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ArrayList;
import java.util.UUID;

@RestController
@RequestMapping("/books")
public class BookController {
    public BookController() {
        books.add(book);
        books.add(book2);
        books.add(book3);
    }

    private Book createBook(String title, String author, Integer year) {
        UUID id = UUID.randomUUID();
        return new Book(id, title, author, year);
    }

    private Book book = createBook("The Hobbit", "J.R.R Tolkien", 1937);
    private Book book2 = createBook("The Lord of the Rings", "", 1954);
    private Book book3 = createBook( "The Hitchhiker's Guide to the Galaxy", "", 1979);

    private List<Book> books = new ArrayList<>();

    @GetMapping
    public List<Book> getBooks() {
        return books;
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable UUID id) {
        for (Book book : books) {
            if (book.id().equals(id)) {
                return book;
            }
        }
        return null;
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        Book newBook = createBook(book.title(), book.author(), book.year());
        books.add(newBook);
        return newBook;
    }

}
