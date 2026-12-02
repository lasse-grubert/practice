package com.practice;


import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/books")
public class BookController {
    public BookController() {
        books.add(book);
        books.add(book2);
        books.add(book3);
    }

    Book book = new Book(1, "The Hobbit", "", 1937);
    Book book2 = new Book(2, "The Lord of the Rings", "", 1954);
    Book book3 = new Book(3, "The Hitchhiker's Guide to the Galaxy", "", 1979);

    List<Book> books = new ArrayList<>();

    @GetMapping
    public List<Book> getBooks() {
        return books;
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return books.get(id -1);
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        books.add(book);
        return book;
    }

}
