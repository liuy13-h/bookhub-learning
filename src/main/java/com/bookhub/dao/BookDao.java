// BookDao.java
package com.bookhub.dao;

import com.bookhub.model.Book;
import java.util.List;

public interface BookDao {
    List<Book> findAll();
}