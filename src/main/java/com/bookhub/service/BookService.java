// BookService.java
package com.bookhub.service;

import com.bookhub.aop.MonitorTime;
import com.bookhub.dao.BookDao;
import com.bookhub.model.Book;
import java.util.List;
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
}