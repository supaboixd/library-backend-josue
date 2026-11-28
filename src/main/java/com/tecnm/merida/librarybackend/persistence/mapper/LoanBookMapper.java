package com.tecnm.merida.librarybackend.persistence.mapper;

import com.tecnm.merida.librarybackend.domain.LoanBook;
import com.tecnm.merida.librarybackend.persistence.entity.PrestamoLibro;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring", uses = {BookMapper.class})
public interface LoanBookMapper {

    @Mappings({
            @Mapping(source = "id.idLibro", target = "bookId"),
            @Mapping(source = "cantidad", target = "quantity"),
            @Mapping(source = "diasPrestamo", target = "loanDays"),
            @Mapping(source = "estado", target = "active")
    })
    LoanBook toLoanBook(PrestamoLibro prestamoLibro);

    @InheritInverseConfiguration
    @Mappings({
            @Mapping(target = "prestamo", ignore = true),
            @Mapping(target = "libro", ignore = true),
            @Mapping(target = "id.idPrestamo", ignore = true)
    })
    PrestamoLibro toPrestamoLibro(LoanBook loanBook);
}