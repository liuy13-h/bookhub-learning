package com.bookhub.dao;

import com.bookhub.model.Book;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class InMemoryBookDao implements BookDao {
    private final List<Book> books = List.of(
            new Book(1L, "978-7-111", "深入理解计算机系统", "Randal E. Bryant", "CS", 3),
            new Book(2L, "978-7-115", "Spring 实战（第6版）", "Craig Walls", "Java", 2),
            new Book(3L, "978-7-302", "Java 核心技术 卷I", "Cay S. Horstmann", "Java", 0)
    );

    @Override
    public List<Book> findAll() {
        return books;
    }
}