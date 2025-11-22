package com.example.mongodb.demo.controller;

import com.example.mongodb.demo.model.Book;
import com.example.mongodb.demo.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(controllers = BookController.class)
public class BookControllerTest {

    @Autowired MockMvc mvc;
    @MockBean BookService service;

    @BeforeEach
    void setup() {
        Book b = new Book("Title", "a1", "c1", 20.0);
        b.setId("id1");
        when(service.getAll()).thenReturn(List.of(b));
    }

    @Test
    void getAll_returnsBooks() throws Exception {
        mvc.perform(get("/api/books")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Title"));
    }
}
