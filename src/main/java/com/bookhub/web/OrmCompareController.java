package com.bookhub.web;

import com.bookhub.jpa.JpaBookService;
import com.bookhub.plus.BookRow;
import com.bookhub.plus.PlusBookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orm")
public class OrmCompareController {

    private final JpaBookService jpaBookService;
    private final PlusBookService plusBookService;

    public OrmCompareController(JpaBookService jpaBookService, PlusBookService plusBookService) {
        this.jpaBookService = jpaBookService;
        this.plusBookService = plusBookService;
    }

    // 测试 JPA 脏检查：借出 1 本书
    @GetMapping("/jpa/borrow/{isbn}")
    public Map<String, Object> borrowByJpa(@PathVariable String isbn) {
        int left = jpaBookService.borrowOne(isbn);
        return Map.of("route", "Spring Data JPA (脏检查自动UPDATE)", "isbn", isbn, "availableCopies", left);
    }

    // 测试 MyBatis-Plus 条件查询
    @GetMapping("/plus/search")
    public List<BookRow> searchByPlus(@RequestParam(required = false) String category,
                                      @RequestParam(required = false) Integer minCopies) {
        return plusBookService.search(category, minCopies);
    }

    // 测试 MyBatis-Plus 显式更新：归还 1 本书
    @GetMapping("/plus/return/{isbn}")
    public Map<String, Object> returnByPlus(@PathVariable String isbn) {
        int left = plusBookService.returnOne(isbn);
        return Map.of("route", "MyBatis-Plus (显式LambdaUpdate)", "isbn", isbn, "availableCopies", left);
    }
}