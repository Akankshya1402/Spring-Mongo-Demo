package com.example.mongodb.demo.service;

import com.example.mongodb.demo.model.Book;
import com.example.mongodb.demo.model.Review;
import com.example.mongodb.demo.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class BookServiceTest {

    @Test
    void addReview_shouldSaveBookWithReview() {
        BookRepository repo = Mockito.mock(BookRepository.class);
        BookService service = new BookService(repo);

        Book book = new Book("T", "authId", "catId", 10.0);
        book.setId("bid");
        when(repo.findById("bid")).thenReturn(Optional.of(book));
        when(repo.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        Review r = new Review("Alice", 5, "Great");
        Book updated = service.addReview("bid", r);

        assertThat(updated).isNotNull();
        assertThat(updated.getReviews()).hasSize(1);
        verify(repo, times(1)).save(any(Book.class));
    }
}
