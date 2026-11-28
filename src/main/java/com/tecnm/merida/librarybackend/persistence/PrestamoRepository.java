package com.tecnm.merida.librarybackend.persistence;

import com.tecnm.merida.librarybackend.domain.Loan;
import com.tecnm.merida.librarybackend.domain.repository.LoanRepository;
import com.tecnm.merida.librarybackend.persistence.crud.PrestamoCrudRepository;
import com.tecnm.merida.librarybackend.persistence.entity.Prestamo;
import com.tecnm.merida.librarybackend.persistence.mapper.LoanMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class PrestamoRepository implements LoanRepository {

    @Autowired
    private PrestamoCrudRepository prestamoCrudRepository;

    @Autowired
    private LoanMapper mapper;

    @Override
    public List<Loan> getAll() {
        return mapper.toLoans((List<Prestamo>) prestamoCrudRepository.findAll());
    }

    @Override
    public Optional<List<Loan>> getByReader(String readerId) {
        return prestamoCrudRepository.findByIdLector(readerId).map(mapper::toLoans);
    }

    @Override
    public Optional<Loan> getLoan(int loanId) {
        return prestamoCrudRepository.findById(loanId).map(mapper::toLoan);
    }

    @Override
    public Loan save(Loan loan) {
        Prestamo prestamo = mapper.toPrestamo(loan);
        if (prestamo.getLibros() != null) {
            prestamo.getLibros().forEach(libro -> libro.setPrestamo(prestamo));
        }
        return mapper.toLoan(prestamoCrudRepository.save(prestamo));
    }

    @Override
    public void delete(int loanId) {
        prestamoCrudRepository.deleteById(loanId);
    }
}