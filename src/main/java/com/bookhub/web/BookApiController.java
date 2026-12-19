package com.bookhub.web;

import com.bookhub.jpa.JpaBookService;
import com.bookhub.model.Book;
import com.bookhub.plus.PlusBookService;
import com.bookhub.service.BookService;
import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
@Validated
public class BookApiController {

    private final BookService bookService;
    private final JpaBookService jpaBookService;
    private final PlusBookService plusBookService;

    public BookApiController(BookService bookService,
                             JpaBookService jpaBookService,
                             PlusBookService plusBookService) {
        this.bookService = bookService;
        this.jpaBookService = jpaBookService;
        this.plusBookService = plusBookService;
    }

    // 1. 读取集合：GET /api/books?category=...&minCopies=...
    @GetMapping
    public List<Book> list(@RequestParam(required = false) String category,
                           @RequestParam(required = false)
                           @Min(value = 0, message = "最小库存不能为负数") Integer minCopies) {
        return bookService.searchBooks(category, minCopies);
    }

    // 2. 读取单个资源：GET /api/books/{isbn}
    @GetMapping("/{isbn}")
    public Book detail(@PathVariable("isbn") String isbn) {
        return bookService.findByIsbn(isbn)
                .orElseThrow(() -> new BookNotFoundException("未找到 ISBN 为 " + isbn + " 的图书"));
    }

    // 3. 业务动作（必须用 POST，不能用 GET！CH09 P28、P38）
    @PostMapping("/{isbn}/borrow")
    public Map<String, Object> borrow(@PathVariable String isbn) {
        int left = jpaBookService.borrowOne(isbn);
        return Map.of("isbn", isbn, "availableCopies", left);
    }

    @PostMapping("/{isbn}/return")
    public Map<String, Object> returnBook(@PathVariable String isbn) {
        int left = plusBookService.returnOne(isbn);
        return Map.of("isbn", isbn, "availableCopies", left);
    }
}