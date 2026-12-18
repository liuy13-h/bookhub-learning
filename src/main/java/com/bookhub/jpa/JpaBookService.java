package com.bookhub.jpa;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class JpaBookService {

    private final BookJpaRepository repository;

    public JpaBookService(BookJpaRepository repository) {
        this.repository = repository;
    }

    @Transactional // 开启事务：查出来的 book 是“受管实体”
    public int borrowOne(String isbn) {
        BookEntity book = repository.findByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("图书不存在: " + isbn));
        if (book.getAvailableCopies() <= 0) {
            throw new IllegalStateException("库存不足，无法借阅");
        }
        // 核心现象（CH07 P16–P18 脏检查）：只调 setter 改内存属性，不调 save/update！
        // 事务提交时，Hibernate 会自动对比前后快照并生成 UPDATE SQL
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        return book.getAvailableCopies();
    }
}