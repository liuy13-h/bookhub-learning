// InMemoryBookDao.java
package com.bookhub.dao;

import com.bookhub.model.Book;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryBookDao implements BookDao {
    private final List<Book> books = List.of(
            new Book("978-7-111", "深入理解计算机系统", "Randal E. Bryant", 3),
            new Book("978-7-115", "Spring 实战（第6版）", "Craig Walls", 2),
            new Book("978-7-302", "Java 核心技术 卷I", "Cay S. Horstmann", 0)
    );

    @Override
    public List<Book> findAll() {
        return books;
    }
}