package com.tecnm.merida.librarybackend.domain.repository;

import com.tecnm.merida.librarybackend.domain.Book;
import java.util.List;
import java.util.Optional;

public interface BookRepository {
    List<Book> getAll();
    Optional<List<Book>> getByCategory(int categoryId);
    Optional<List<Book>> getScarceBooks(int quantity);
    Optional<Book> getBook(int bookId);
    Book save(Book book);
    void delete(int bookId);
}