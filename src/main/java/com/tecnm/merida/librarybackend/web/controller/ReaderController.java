package com.tecnm.merida.librarybackend.web.controller;

import com.tecnm.merida.librarybackend.domain.Reader;
import com.tecnm.merida.librarybackend.domain.service.ReaderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/readers")
@Tag(name = "Lectores", description = "Gestión del padrón de lectores y usuarios de la biblioteca")
@SecurityRequirement(name = "bearerAuth")
public class ReaderController {

    @Autowired
    private ReaderService readerService;

    @GetMapping
    @Operation(summary = "Listar todos los lectores", description = "Obtiene la lista completa de lectores registrados.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de lectores obtenida correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Recurso no encontrado", content = @Content)
    })
    public ResponseEntity<List<Reader>> getAll() {
        return new ResponseEntity<>(readerService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener lector por matrícula/ID", description = "Busca un lector mediante su identificador alfanumérico.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lector encontrado"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Lector no encontrado", content = @Content)
    })
    public ResponseEntity<Reader> getReader(
            @Parameter(description = "Matrícula o identificador del lector", example = "E22080123")
            @PathVariable("id") String readerId) {
        return readerService.getReader(readerId)
                .map(reader -> new ResponseEntity<>(reader, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    @Operation(summary = "Registrar nuevo lector", description = "Da de alta un nuevo lector en el sistema de biblioteca.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Lector registrado exitosamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Recurso no encontrado", content = @Content)
    })
    public ResponseEntity<Reader> save(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del lector a registrar",
                    required = true,
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            name = "Nuevo Lector Estudiante",
                            value = "{\"readerId\": \"E22080123\", \"firstName\": \"Josue\", \"lastName\": \"Aviles Flores\", \"phone\": \"9991234567\", \"address\": \"Calle 60 Norte, Merida, Yucatan\", \"email\": \"josue.aviles@merida.tecnm.mx\"}"
                    ))
            )
            @RequestBody Reader reader) {
        return new ResponseEntity<>(readerService.save(reader), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar datos del lector", description = "Modifica la información de contacto de un lector registrado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lector actualizado correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Lector no encontrado", content = @Content)
    })
    public ResponseEntity<Reader> update(
            @Parameter(description = "Matrícula del lector a actualizar", example = "E22080123")
            @PathVariable("id") String readerId,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos actualizados del lector",
                    required = true,
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            name = "Actualizar Lector",
                            value = "{\"readerId\": \"E22080123\", \"firstName\": \"Josue\", \"lastName\": \"Aviles Flores\", \"phone\": \"9999876543\", \"address\": \"Av. Tecnologico, Merida, Yucatan\", \"email\": \"josue.aviles@merida.tecnm.mx\"}"
                    ))
            )
            @RequestBody Reader reader) {
        return readerService.update(readerId, reader)
                .map(updated -> new ResponseEntity<>(updated, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar lector", description = "Elimina un lector si no tiene préstamos históricos vinculados.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lector eliminado correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Lector no encontrado", content = @Content)
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "Matrícula del lector a eliminar", example = "E22080123")
            @PathVariable("id") String readerId) {
        return readerService.delete(readerId)
                ? new ResponseEntity<>(HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}