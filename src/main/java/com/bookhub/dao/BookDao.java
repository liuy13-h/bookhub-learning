package com.bookhub.dao;

import com.bookhub.model.Book;
import java.util.List;
import java.util.Optional;

public interface BookDao {
    List<Book> findAll();
    default List<Book> findByConditions(String category, Integer minCopies) { return findAll(); }
    default Optional<Book> findByIsbn(String isbn) { return Optional.empty(); }
}