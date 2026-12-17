package com.bookhub.dao;

import com.bookhub.model.Book;
import com.bookhub.persistence.BookMapper;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Primary
public class MyBatisBookDao implements BookDao {

    private final BookMapper bookMapper;

    public MyBatisBookDao(BookMapper bookMapper) {
        this.bookMapper = bookMapper;
    }

    @Override
    public List<Book> findAll() {
        return bookMapper.findByConditions(null, null);
    }

    public List<Book> findByConditions(String category, Integer minCopies) {
        return bookMapper.findByConditions(category, minCopies);
    }

    public Optional<Book> findByIsbn(String isbn) {
        return Optional.ofNullable(bookMapper.findByIsbn(isbn));
    }
}