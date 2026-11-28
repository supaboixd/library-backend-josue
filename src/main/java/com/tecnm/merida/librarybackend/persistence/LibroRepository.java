package com.tecnm.merida.librarybackend.persistence;

import com.tecnm.merida.librarybackend.domain.Book;
import com.tecnm.merida.librarybackend.domain.repository.BookRepository;
import com.tecnm.merida.librarybackend.persistence.crud.LibroCrudRepository;
import com.tecnm.merida.librarybackend.persistence.entity.Libro;
import com.tecnm.merida.librarybackend.persistence.mapper.BookMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class LibroRepository implements BookRepository {

    @Autowired
    private LibroCrudRepository libroCrudRepository;

    @Autowired
    private BookMapper mapper;

    @Override
    public List<Book> getAll() {
        List<Libro> libros = (List<Libro>) libroCrudRepository.findAll();
        return mapper.toBooks(libros);
    }

    @Override
    public Optional<List<Book>> getByCategory(int categoryId) {
        List<Libro> libros = libroCrudRepository.findByIdCategoriaOrderByTituloAsc(categoryId);
        return Optional.of(mapper.toBooks(libros));
    }

    @Override
    public Optional<List<Book>> getScarceBooks(int quantity) {
        Optional<List<Libro>> libros = libroCrudRepository.findByStockLessThanAndEstado(quantity, true);
        return libros.map(mapper::toBooks);
    }

    @Override
    public Optional<Book> getBook(int bookId) {
        return libroCrudRepository.findById(bookId).map(mapper::toBook);
    }

    @Override
    public Book save(Book book) {
        Libro libro = mapper.toLibro(book);
        return mapper.toBook(libroCrudRepository.save(libro));
    }

    @Override
    public void delete(int bookId) {
        libroCrudRepository.deleteById(bookId);
    }
}