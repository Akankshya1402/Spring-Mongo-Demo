package com.example.mongodb.demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "books")
public class Book {

    @Id
    private String id;
    private String title;
    private String authorId;    // reference to Author _id
    private String categoryId;  // reference to Category _id
    private double price;
    private List<Review> reviews = new ArrayList<>();

    public Book() {}

    public Book(String title, String authorId, String categoryId, double price) {
        this.title = title;
        this.authorId = authorId;
        this.categoryId = categoryId;
        this.price = price;
    }

    // getters / setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthorId() { return authorId; }
    public void setAuthorId(String authorId) { this.authorId = authorId; }
    public String getCategoryId() { return categoryId; }
    public void setCategoryId(String categoryId) { this.categoryId = categoryId; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public List<Review> getReviews() { return reviews; }
    public void setReviews(List<Review> reviews) { this.reviews = reviews; }
    public void addReview(Review r) { this.reviews.add(r); }
}
