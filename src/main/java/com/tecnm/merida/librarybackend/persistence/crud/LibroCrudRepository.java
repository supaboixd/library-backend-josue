package com.tecnm.merida.librarybackend.persistence.crud;

import com.tecnm.merida.librarybackend.persistence.entity.Libro;
import org.springframework.data.repository.CrudRepository;
import java.util.List;
import java.util.Optional;

public interface LibroCrudRepository extends CrudRepository<Libro, Integer> {
    List<Libro> findByIdCategoriaOrderByTituloAsc(Integer idCategoria);
    Optional<List<Libro>> findByStockLessThanAndEstado(Integer stock, Boolean estado);
}