package org.example.ex_01.controller;
import lombok.RequiredArgsConstructor;
import org.example.ex_01.model.Book;
import org.example.ex_01.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping
    public ResponseEntity<?> getAll(){

        return ResponseEntity.ok(
                bookService.getAll()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable Long id
    ){

        Book book=bookService.getById(id);

        if(book==null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(book);
    }

    @PostMapping
    public ResponseEntity<?> create(
            @RequestBody Book book
    ){

        Book created=bookService.create(book);

        return ResponseEntity
                .created(
                        URI.create("/api/books/"+created.getId())
                )
                .body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody Book book
    ){

        Book updated=bookService.update(id,book);

        if(updated==null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
            @PathVariable Long id
    ){

        boolean deleted=bookService.delete(id);

        if(!deleted){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

}
