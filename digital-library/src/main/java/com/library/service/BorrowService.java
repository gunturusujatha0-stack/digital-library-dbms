package com.library.service;

import com.library.entity.Book;
import com.library.entity.BorrowRecord;
import com.library.repository.BookRepository;
import com.library.repository.BorrowRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BorrowService {

    @Autowired
    private BorrowRecordRepository borrowRepository;

    @Autowired
    private BookRepository bookRepository;

    public BorrowRecord borrowBook(BorrowRecord record) {

    	Book book = bookRepository.findById(record.getBookId())
    	        .orElse(null);

    	if (book == null) {
    	    throw new RuntimeException(
    	        "Book not found with ID: " + record.getBookId()
    	    );
    	}

        book.setAvailable(false);
        bookRepository.save(book);

        record.setBorrowDate(LocalDate.now());

        return borrowRepository.save(record);
    }

    public BorrowRecord returnBook(Long id) {

        BorrowRecord record = borrowRepository.findById(id)
                .orElseThrow();

        record.setReturnDate(LocalDate.now());

        Book book = bookRepository.findById(record.getBookId())
                .orElseThrow();

        book.setAvailable(true);

        bookRepository.save(book);

        return borrowRepository.save(record);
    }

    public List<BorrowRecord> getAllBorrowRecords() {
        return borrowRepository.findAll();
    }
}