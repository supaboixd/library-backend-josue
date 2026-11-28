package com.tecnm.merida.librarybackend.persistence.crud;

import com.tecnm.merida.librarybackend.persistence.entity.Prestamo;
import org.springframework.data.repository.CrudRepository;
import java.util.List;
import java.util.Optional;

public interface PrestamoCrudRepository extends CrudRepository<Prestamo, Integer> {
    Optional<List<Prestamo>> findByIdLector(String idLector);
}