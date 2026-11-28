package com.tecnm.merida.librarybackend.persistence.crud;

import com.tecnm.merida.librarybackend.persistence.entity.Categoria;
import org.springframework.data.repository.CrudRepository;

public interface CategoriaCrudRepository extends CrudRepository<Categoria, Integer> {
}