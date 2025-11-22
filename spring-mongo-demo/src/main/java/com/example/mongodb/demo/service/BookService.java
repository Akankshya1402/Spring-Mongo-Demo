package com.example.mongodb.demo.service;

import com.example.mongodb.demo.model.Book;
import com.example.mongodb.demo.model.Review;
import com.example.mongodb.demo.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public Book save(Book b) {
        return repo.save(b);
    }

    public List<Book> getAll() {
        return repo.findAll();
    }

    public Optional<Book> getById(String id) {
        return repo.findById(id);
    }

    // UPDATED — matches your new Book.java fields
    public Book update(String id, Book updatedBook) {
        return repo.findById(id).map(existing -> {

            existing.setTitle(updatedBook.getTitle());
            existing.setAuthorId(updatedBook.getAuthorId());
            existing.setCategoryId(updatedBook.getCategoryId());
            existing.setPrice(updatedBook.getPrice());

            return repo.save(existing);
        }).orElse(null);
    }

    public void delete(String id) {
        repo.deleteById(id);
    }

    // ADD REVIEW
    public Book addReview(String bookId, Review review) {
        return repo.findById(bookId).map(book -> {
            book.addReview(review);
            return repo.save(book);
        }).orElse(null);
    }

    // GET REVIEWS
    public List<Review> getReviews(String bookId) {
        return repo.findById(bookId)
                .map(Book::getReviews)
                .orElse(List.of());
    }
}

