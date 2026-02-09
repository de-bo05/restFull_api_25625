package com.example.library.controller;

import com.example.library.model.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/books")
public class BookController {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public BookController() {
        books.add(new Book(idCounter.getAndIncrement(), "Effective Java", "Joshua Bloch", "9780134685991", 2018));
        books.add(new Book(idCounter.getAndIncrement(), "Clean Code", "Robert C. Martin", "9780132350884", 2008));
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAll(@RequestParam(required = false) String title,
                                             @RequestParam(required = false) String author) {
        List<Book> result = books;
        if (title != null) {
            result = result.stream().filter(b -> b.getTitle().toLowerCase().contains(title.toLowerCase())).collect(Collectors.toList());
        }
        if (author != null) {
            result = result.stream().filter(b -> b.getAuthor().toLowerCase().contains(author.toLowerCase())).collect(Collectors.toList());
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {
        Optional<Book> opt = books.stream().filter(b -> b.getId().equals(id)).findFirst();
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<Book> create(@RequestBody Book book) {
        book.setId(idCounter.getAndIncrement());
        books.add(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> replace(@PathVariable Long id, @RequestBody Book book) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId().equals(id)) {
                book.setId(id);
                books.set(i, book);
                return ResponseEntity.ok(book);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Book> patchTitle(@PathVariable Long id, @RequestParam(required = false) String title) {
        for (Book b : books) {
            if (b.getId().equals(id)) {
                if (title != null) b.setTitle(title);
                return ResponseEntity.ok(b);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean removed = books.removeIf(b -> b.getId().equals(id));
        if (removed) return ResponseEntity.noContent().build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
