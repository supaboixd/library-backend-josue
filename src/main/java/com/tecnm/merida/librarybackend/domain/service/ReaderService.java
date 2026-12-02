package com.tecnm.merida.librarybackend.domain.service;

import com.tecnm.merida.librarybackend.domain.Reader;
import com.tecnm.merida.librarybackend.domain.repository.ReaderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ReaderService {

    @Autowired
    private ReaderRepository readerRepository;

    public List<Reader> getAll() {
        return readerRepository.getAll();
    }

    public Optional<Reader> getReader(String readerId) {
        return readerRepository.getReader(readerId);
    }

    public Reader save(Reader reader) {
        if (reader.getReaderId() == null || reader.getReaderId().isBlank()) {
            throw new IllegalArgumentException("El campo readerId es obligatorio.");
        }
        if (readerRepository.getReader(reader.getReaderId()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un lector con el ID: " + reader.getReaderId() + ". Usa PUT para actualizarlo.");
        }
        return readerRepository.save(reader);
    }

    public Optional<Reader> update(String readerId, Reader reader) {
        return getReader(readerId).map(existing -> {
            reader.setReaderId(readerId);
            return readerRepository.save(reader);
        });
    }

    public boolean delete(String readerId) {
        return getReader(readerId).map(reader -> {
            readerRepository.delete(readerId);
            return true;
        }).orElse(false);
    }
}