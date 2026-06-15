package com.library.service;

import com.library.entity.Book;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository repository;

    // Get all books
    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    // Get book by id
    public Book getBookById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Add book
    public Book saveBook(Book book) {
        return repository.save(book);
    }

    // Update book
    public Book updateBook(Long id, Book book) {

        Book existingBook = repository.findById(id).orElse(null);

        if (existingBook != null) {

            existingBook.setTitle(book.getTitle());
            existingBook.setAuthor(book.getAuthor());
            existingBook.setCategory(book.getCategory());
            existingBook.setAvailable(book.getAvailable());

            return repository.save(existingBook);
        }

        return null;
    }

    // Delete book
    public void deleteBook(Long id) {
        repository.deleteById(id);
    }

    // Search books by title
    public List<Book> searchBooks(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }

    // Filter books by category
    public List<Book> getBooksByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }
}