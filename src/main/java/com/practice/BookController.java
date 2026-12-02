package com.practice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    private Book updateBook(UUID id, String title, String author, Integer year) {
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
    public ResponseEntity<Book> getBookById(@PathVariable UUID id) {
        for (Book book : books) {
            if (book.id().equals(id)) {
                return ResponseEntity.ok(book);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book newBook = createBook(book.title(), book.author(), book.year());
        books.add(newBook);
        return ResponseEntity.status(HttpStatus.CREATED).body(newBook);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable UUID id, @RequestBody Book newBook) {
        for (Book oldBook : books) {
            if (oldBook.id().equals(id)) {
                Integer index = books.indexOf(oldBook);
                books.set(index, updateBook(id, newBook.title(), newBook.author(), newBook.year()));
                return ResponseEntity.ok(books.get(index));
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteBook(@PathVariable UUID id) {
       boolean remove =  books.removeIf(book -> book.id().equals(id));
       if (remove) {
           return ResponseEntity.noContent().build();
       }
       return ResponseEntity.notFound().build();
    }

}
