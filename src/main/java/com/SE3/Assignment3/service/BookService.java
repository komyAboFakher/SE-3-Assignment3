package com.SE3.Assignment3.service;

import com.SE3.Assignment3.model.Book;

import java.util.List;

public interface BookService {

    List<Book> getAllBooks();

    Book addBook(Book book);

    void deleteBook(Long id);
}
