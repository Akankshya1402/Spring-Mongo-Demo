package com.example.mongodb.demo.service;

import com.example.mongodb.demo.model.Category;
import com.example.mongodb.demo.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    private final CategoryRepository repo;
    public CategoryService(CategoryRepository repo) { this.repo = repo; }

    public Category save(Category c) { return repo.save(c); }
    public List<Category> findAll() { return repo.findAll(); }
    public Optional<Category> findById(String id) { return repo.findById(id); }
    public void delete(String id) { repo.deleteById(id); }
}
