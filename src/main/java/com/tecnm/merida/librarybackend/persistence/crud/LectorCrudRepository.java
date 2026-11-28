package com.tecnm.merida.librarybackend.persistence.crud;

import com.tecnm.merida.librarybackend.persistence.entity.Lector;
import org.springframework.data.repository.CrudRepository;

public interface LectorCrudRepository extends CrudRepository<Lector, String> {
}