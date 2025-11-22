package com.example.mongodb.demo.service;

import com.example.mongodb.demo.model.Author;
import com.example.mongodb.demo.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {
    private final AuthorRepository repo;
    public AuthorService(AuthorRepository repo) { this.repo = repo; }

    public Author save(Author a) { return repo.save(a); }
    public List<Author> findAll() { return repo.findAll(); }
    public Optional<Author> findById(String id) { return repo.findById(id); }
    public void delete(String id) { repo.deleteById(id); }
}
