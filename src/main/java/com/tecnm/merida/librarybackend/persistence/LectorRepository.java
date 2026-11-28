package com.tecnm.merida.librarybackend.persistence;

import com.tecnm.merida.librarybackend.domain.Reader;
import com.tecnm.merida.librarybackend.domain.repository.ReaderRepository;
import com.tecnm.merida.librarybackend.persistence.crud.LectorCrudRepository;
import com.tecnm.merida.librarybackend.persistence.entity.Lector;
import com.tecnm.merida.librarybackend.persistence.mapper.ReaderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class LectorRepository implements ReaderRepository {

    @Autowired
    private LectorCrudRepository lectorCrudRepository;

    @Autowired
    private ReaderMapper mapper;

    @Override
    public List<Reader> getAll() {
        List<Lector> lectores = (List<Lector>) lectorCrudRepository.findAll();
        return mapper.toReaders(lectores);
    }

    @Override
    public Optional<Reader> getReader(String readerId) {
        return lectorCrudRepository.findById(readerId).map(mapper::toReader);
    }

    @Override
    public Reader save(Reader reader) {
        Lector lector = mapper.toLector(reader);
        return mapper.toReader(lectorCrudRepository.save(lector));
    }

    @Override
    public void delete(String readerId) {
        lectorCrudRepository.deleteById(readerId);
    }
}