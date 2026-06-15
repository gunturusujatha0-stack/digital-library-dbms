package com.library.controller;

import com.library.entity.BorrowRecord;
import com.library.service.BorrowService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/borrow")
@CrossOrigin(origins = "*")
public class BorrowController {

    @Autowired
    private BorrowService service;

    @PostMapping
    public BorrowRecord borrowBook(
            @RequestBody BorrowRecord record) {

        return service.borrowBook(record);
    }

    @PutMapping("/return/{id}")
    public BorrowRecord returnBook(
            @PathVariable Long id) {

        return service.returnBook(id);
    }

    @GetMapping
    public List<BorrowRecord> getAllBorrowRecords() {

        return service.getAllBorrowRecords();
    }
}