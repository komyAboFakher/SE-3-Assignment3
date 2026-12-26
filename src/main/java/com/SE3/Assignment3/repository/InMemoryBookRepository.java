package com.SE3.Assignment3.repository;

import com.SE3.Assignment3.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryBookRepository implements BookRepository {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);


    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public Book save(Book book) {
        book.setId(idGenerator.getAndIncrement());
        books.add(book);
        return book;
    }

    @Override
    public boolean deleteById(Long id) {
        return books.removeIf(book -> book.getId().equals(id));
    }
}
