// BookService.java
package com.bookhub.service;

import com.bookhub.dao.BookDao;
import com.bookhub.model.Book;
import java.util.List;

public class BookService {
    private final BookDao bookDao;

    public BookService(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    public List<Book> listAllBooks() {
        return bookDao.findAll();
    }
}