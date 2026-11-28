package com.tecnm.merida.librarybackend.persistence.mapper;

import com.tecnm.merida.librarybackend.domain.Loan;
import com.tecnm.merida.librarybackend.persistence.entity.Prestamo;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import java.util.List;

@Mapper(componentModel = "spring", uses = {LoanBookMapper.class})
public interface LoanMapper {

    @Mappings({
            @Mapping(source = "idPrestamo", target = "loanId"),
            @Mapping(source = "idLector", target = "readerId"),
            @Mapping(source = "fechaPrestamo", target = "loanDate"),
            @Mapping(source = "fechaDevolucion", target = "returnDate"),
            @Mapping(source = "comentario", target = "comment"),
            @Mapping(source = "estado", target = "status"),
            @Mapping(source = "libros", target = "items")
    })
    Loan toLoan(Prestamo prestamo);
    List<Loan> toLoans(List<Prestamo> prestamos);

    @InheritInverseConfiguration
    @Mapping(target = "lector", ignore = true)
    Prestamo toPrestamo(Loan loan);
}