package com.tecnm.merida.librarybackend.persistence.mapper;

import com.tecnm.merida.librarybackend.domain.Reader;
import com.tecnm.merida.librarybackend.persistence.entity.Lector;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ReaderMapper {

    @Mappings({
            @Mapping(source = "idLector", target = "readerId"),
            @Mapping(source = "nombre", target = "firstName"),
            @Mapping(source = "apellidos", target = "lastName"),
            @Mapping(source = "celular", target = "phone"),
            @Mapping(source = "direccion", target = "address"),
            @Mapping(source = "correoElectronico", target = "email")
    })
    Reader toReader(Lector lector);
    List<Reader> toReaders(List<Lector> lectores);

    @InheritInverseConfiguration
    @Mapping(target = "prestamos", ignore = true)
    Lector toLector(Reader reader);
}