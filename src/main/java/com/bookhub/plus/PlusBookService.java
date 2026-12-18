package com.bookhub.plus;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PlusBookService {

    private final BookPlusMapper mapper;

    public PlusBookService(BookPlusMapper mapper) {
        this.mapper = mapper;
    }

    public List<BookRow> search(String category, Integer minCopies) {
        return mapper.selectList(Wrappers.<BookRow>lambdaQuery()
                .eq(category != null && !category.isBlank(), BookRow::getCategory, category)
                .ge(minCopies != null, BookRow::getAvailableCopies, minCopies));
    }

    @Transactional
    public int returnOne(String isbn) {
        BookRow row = mapper.selectOne(Wrappers.<BookRow>lambdaQuery().eq(BookRow::getIsbn, isbn));
        if (row == null) {
            throw new IllegalArgumentException("图书不存在: " + isbn);
        }
        int nextCopies = row.getAvailableCopies() + 1;
        // 注意（CH07 P41）：这里就算调 row.setAvailableCopies(nextCopies) 也不会自动写库！
        // 必须显式调用 mapper.update(...) 才会发出 UPDATE SQL
        int affected = mapper.update(null, Wrappers.<BookRow>lambdaUpdate()
                .eq(BookRow::getIsbn, isbn)
                .set(BookRow::getAvailableCopies, nextCopies));
        if (affected != 1) {
            throw new IllegalStateException("归还更新失败");
        }
        return nextCopies;
    }
}