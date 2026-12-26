package com.SE3.Assignment3.repository;

import com.SE3.Assignment3.model.Book;
import java.util.List;
import java.util.Optional;

public interface BookRepository {
    List<Book> findAll();
    Book save(Book book);
    boolean deleteById(Long id);
}