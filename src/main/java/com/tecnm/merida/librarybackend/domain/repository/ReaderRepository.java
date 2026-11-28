package com.tecnm.merida.librarybackend.domain.repository;

import com.tecnm.merida.librarybackend.domain.Reader;
import java.util.List;
import java.util.Optional;

public interface ReaderRepository {
    List<Reader> getAll();
    Optional<Reader> getReader(String readerId);
    Reader save(Reader reader);
    void delete(String readerId);
}