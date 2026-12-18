package com.bookhub.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BookJpaRepository extends JpaRepository<BookEntity, Long> {
    // 派生查询：Spring Data JPA 根据方法名自动生成 WHERE isbn = ?
    Optional<BookEntity> findByIsbn(String isbn);

    // 派生查询：自动生成 WHERE category = ? AND available_copies >= ?
    List<BookEntity> findByCategoryAndAvailableCopiesGreaterThanEqual(String category, int minCopies);
}