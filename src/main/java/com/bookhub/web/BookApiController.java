package com.bookhub.web;

import com.bookhub.model.Book;
import com.bookhub.service.BookService;
import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@Validated // 开启方法参数校验（如 @Min）
public class BookApiController {

    private final BookService bookService;

    public BookApiController(BookService bookService) {
        this.bookService = bookService;
    }

    // 1. 查询参数 + 校验：GET /api/books?minCopies=1
    @GetMapping
    public List<Book> list(@RequestParam(defaultValue = "0")
                           @Min(value = 0, message = "最小库存不能为负数") int minCopies) {
        return bookService.listAllBooks().stream()
                .filter(b -> b.getAvailableCopies() >= minCopies)
                .toList();
    }

    // 2. 路径变量：GET /api/books/978-7-111
    @GetMapping("/{isbn}")
    public Book detail(@PathVariable("isbn") String isbn) {
        return bookService.listAllBooks().stream()
                .filter(b -> b.getIsbn().equals(isbn))
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException("未找到 ISBN 为 " + isbn + " 的图书"));
    }
}