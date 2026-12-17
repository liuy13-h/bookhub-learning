package com.bookhub.persistence;

import com.bookhub.model.Book;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface BookMapper {
    List<Book> findByConditions(@Param("category") String category,
                                @Param("minCopies") Integer minCopies);

    Book findByIsbn(@Param("isbn") String isbn);
}