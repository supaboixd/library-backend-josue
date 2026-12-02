package com.tecnm.merida.librarybackend.domain.service;

import com.tecnm.merida.librarybackend.domain.Loan;
import com.tecnm.merida.librarybackend.domain.LoanBook;
import com.tecnm.merida.librarybackend.domain.repository.BookRepository;
import com.tecnm.merida.librarybackend.domain.repository.LoanRepository;
import com.tecnm.merida.librarybackend.domain.repository.ReaderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LoanService {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private ReaderRepository readerRepository;

    @Autowired
    private BookRepository bookRepository;

    public List<Loan> getAll() {
        return loanRepository.getAll();
    }

    public Optional<Loan> getLoan(int loanId) {
        return loanRepository.getLoan(loanId);
    }

    public Optional<List<Loan>> getByReader(String readerId) {
        return loanRepository.getByReader(readerId);
    }

    @Transactional
    public Loan save(Loan loan) {
        if (loan.getLoanId() != null) {
            if (loanRepository.getLoan(loan.getLoanId()).isPresent()) {
                throw new IllegalArgumentException("Ya existe un préstamo con el ID: " + loan.getLoanId() + ". Usa PUT para actualizarlo.");
            }
            loan.setLoanId(null);
        }
        prepareAndValidateLoan(loan);
        return loanRepository.save(loan);
    }

    @Transactional
    public Optional<Loan> update(int loanId, Loan loan) {
        return getLoan(loanId).map(existing -> {
            loan.setLoanId(loanId);
            if (loan.getLoanDate() == null) {
                loan.setLoanDate(existing.getLoanDate());
            }
            prepareAndValidateLoan(loan);
            return loanRepository.save(loan);
        });
    }

    private void prepareAndValidateLoan(Loan loan) {
        if (loan.getReaderId() == null || readerRepository.getReader(loan.getReaderId()).isEmpty()) {
            throw new IllegalArgumentException("El lector con ID '" + loan.getReaderId() + "' no existe.");
        }
        if (loan.getItems() == null || loan.getItems().isEmpty()) {
            throw new IllegalArgumentException("El préstamo debe incluir al menos un libro en 'items'.");
        }
        for (LoanBook item : loan.getItems()) {
            if (item.getBookId() == null || bookRepository.getBook(item.getBookId()).isEmpty()) {
                throw new IllegalArgumentException("El libro con ID '" + item.getBookId() + "' no existe.");
            }
            if (item.getQuantity() == null || item.getQuantity() <= 0) {
                item.setQuantity(1);
            }
            if (item.getLoanDays() == null || item.getLoanDays() <= 0) {
                item.setLoanDays(7);
            }
            if (item.getActive() == null) {
                item.setActive(true);
            }
        }
        if (loan.getLoanDate() == null) {
            loan.setLoanDate(LocalDateTime.now());
        }
        if (loan.getStatus() == null || loan.getStatus().isBlank()) {
            loan.setStatus("ACTIVO");
        }
    }

    public boolean delete(int loanId) {
        return getLoan(loanId).map(loan -> {
            loanRepository.delete(loanId);
            return true;
        }).orElse(false);
    }
}