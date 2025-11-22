package com.example.mongodb.demo.controller;

import com.example.mongodb.demo.model.Author;
import com.example.mongodb.demo.service.AuthorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {
    private final AuthorService service;
    public AuthorController(AuthorService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Author> create(@RequestBody Author author) {
        Author saved = service.save(author);
        return ResponseEntity.created(URI.create("/api/authors/" + saved.getId())).body(saved);
    }

    @GetMapping
    public List<Author> list() { return service.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Author> get(@PathVariable String id) {
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id); return ResponseEntity.noContent().build();
    }
}
