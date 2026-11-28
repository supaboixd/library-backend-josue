package com.tecnm.merida.librarybackend.persistence.mapper;

import com.tecnm.merida.librarybackend.domain.Book;
import com.tecnm.merida.librarybackend.persistence.entity.Libro;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import java.util.List;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class})
public interface BookMapper {

    @Mappings({
            @Mapping(source = "idLibro", target = "bookId"),
            @Mapping(source = "titulo", target = "title"),
            @Mapping(source = "autor", target = "author"),
            @Mapping(source = "isbn", target = "isbn"),
            @Mapping(source = "idCategoria", target = "categoryId"),
            @Mapping(source = "stock", target = "stock"),
            @Mapping(source = "estado", target = "active"),
            @Mapping(source = "categoria", target = "category")
    })
    Book toBook(Libro libro);
    List<Book> toBooks(List<Libro> libros);

    @InheritInverseConfiguration
    Libro toLibro(Book book);
}