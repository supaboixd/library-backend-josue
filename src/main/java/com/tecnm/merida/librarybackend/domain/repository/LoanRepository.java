package com.tecnm.merida.librarybackend.domain.repository;

import com.tecnm.merida.librarybackend.domain.Loan;
import java.util.List;
import java.util.Optional;

public interface LoanRepository {
    List<Loan> getAll();
    Optional<List<Loan>> getByReader(String readerId);
    Optional<Loan> getLoan(int loanId);
    Loan save(Loan loan);
    void delete(int loanId);
}