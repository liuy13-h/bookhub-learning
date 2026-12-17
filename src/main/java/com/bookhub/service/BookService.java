// BookService.java
package com.bookhub.service;

import com.bookhub.aop.MonitorTime;
import com.bookhub.dao.BookDao;
import com.bookhub.model.Book;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class BookService {
    private final BookDao bookDao;

    public BookService(BookDao bookDao) {
        this.bookDao = bookDao;
    }
    @MonitorTime
    public List<Book> listAllBooks(){
        return bookDao.findAll();
    }

    @MonitorTime
    public List<Book> searchBooks(String category, Integer minCopies) {
        return bookDao.findByConditions(category, minCopies);
    }

    @MonitorTime
    public Optional<Book> findByIsbn(String isbn) {
        return bookDao.findByIsbn(isbn);
    }
}