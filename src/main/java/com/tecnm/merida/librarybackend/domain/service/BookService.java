package com.tecnm.merida.librarybackend.domain.service;

import com.tecnm.merida.librarybackend.domain.Book;
import com.tecnm.merida.librarybackend.domain.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAll() {
        return bookRepository.getAll();
    }

    public Optional<Book> getBook(int bookId) {
        return bookRepository.getBook(bookId);
    }

    public Optional<List<Book>> getByCategory(int categoryId) {
        return bookRepository.getByCategory(categoryId);
    }

    public Optional<List<Book>> getScarceBooks(int quantity) {
        return bookRepository.getScarceBooks(quantity);
    }

    public Book save(Book book) {
        if (book.getBookId() != null) {
            if (bookRepository.getBook(book.getBookId()).isPresent()) {
                throw new IllegalArgumentException("Ya existe un libro con el ID: " + book.getBookId() + ". Usa PUT para actualizarlo.");
            }
            book.setBookId(null);
        }
        if (book.getActive() == null) {
            book.setActive(true);
        }
        if (book.getStock() == null) {
            book.setStock(1);
        }
        return bookRepository.save(book);
    }

    public Optional<Book> update(int bookId, Book book) {
        return getBook(bookId).map(existing -> {
            book.setBookId(bookId);
            return bookRepository.save(book);
        });
    }

    public boolean delete(int bookId) {
        return getBook(bookId).map(book -> {
            bookRepository.delete(bookId);
            return true;
        }).orElse(false);
    }
}
