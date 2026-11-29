package com.tecnm.merida.librarybackend.web.controller;

import com.tecnm.merida.librarybackend.domain.Loan;
import com.tecnm.merida.librarybackend.domain.service.LoanService;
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
@RequestMapping("/loans")
@Tag(name = "Préstamos (Maestro-Detalle)", description = "Gestión transaccional de préstamos de libros con persistencia en cascada")
@SecurityRequirement(name = "bearerAuth")
public class LoanController {

    @Autowired
    private LoanService loanService;

    @GetMapping
    @Operation(summary = "Listar todos los préstamos", description = "Obtiene todos los préstamos registrados junto con su lista anidada de libros.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de préstamos obtenida correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Recurso no encontrado", content = @Content)
    })
    public ResponseEntity<List<Loan>> getAll() {
        return new ResponseEntity<>(loanService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener préstamo por ID", description = "Consulta la cabecera del préstamo y el detalle de libros prestados.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Préstamo encontrado"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Préstamo no encontrado", content = @Content)
    })
    public ResponseEntity<Loan> getLoan(
            @Parameter(description = "ID numérico del préstamo", example = "1")
            @PathVariable("id") int loanId) {
        return loanService.getLoan(loanId)
                .map(loan -> new ResponseEntity<>(loan, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/reader/{readerId}")
    @Operation(summary = "Historial de préstamos por lector", description = "Obtiene todos los préstamos asociados a la matrícula de un lector.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Préstamos del lector obtenidos correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "No se encontraron préstamos para el lector especificado", content = @Content)
    })
    public ResponseEntity<List<Loan>> getByReader(
            @Parameter(description = "Matrícula del lector", example = "E22080123")
            @PathVariable("readerId") String readerId) {
        return loanService.getByReader(readerId)
                .filter(loans -> !loans.isEmpty())
                .map(loans -> new ResponseEntity<>(loans, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    @Operation(summary = "Registrar préstamo Maestro-Detalle", description = "Crea la cabecera del préstamo y persiste automáticamente en cascada el detalle de libros en 'prestamos_libros'.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Préstamo y detalle de libros persistidos exitosamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Lector o libro referenciado no encontrado", content = @Content)
    })
    public ResponseEntity<Loan> save(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "JSON anidado con la cabecera del préstamo (Maestro) y la lista de libros (Detalle)",
                    required = true,
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            name = "Préstamo con Múltiples Libros",
                            value = "{\n" +
                                    "  \"readerId\": \"E22080123\",\n" +
                                    "  \"returnDate\": \"2026-12-08T18:00:00\",\n" +
                                    "  \"comment\": \"Préstamo para proyecto de sistemas distribuidos\",\n" +
                                    "  \"status\": \"ACTIVO\",\n" +
                                    "  \"items\": [\n" +
                                    "    {\n" +
                                    "      \"bookId\": 1,\n" +
                                    "      \"quantity\": 1,\n" +
                                    "      \"loanDays\": 7,\n" +
                                    "      \"active\": true\n" +
                                    "    },\n" +
                                    "    {\n" +
                                    "      \"bookId\": 2,\n" +
                                    "      \"quantity\": 2,\n" +
                                    "      \"loanDays\": 14,\n" +
                                    "      \"active\": true\n" +
                                    "    }\n" +
                                    "  ]\n" +
                                    "}"
                    ))
            )
            @RequestBody Loan loan) {
        return new ResponseEntity<>(loanService.save(loan), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar préstamo Maestro-Detalle", description = "Actualiza el estado, fecha de devolución o libros asociados a un préstamo existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Préstamo actualizado correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Préstamo no encontrado", content = @Content)
    })
    public ResponseEntity<Loan> update(
            @Parameter(description = "ID numérico del préstamo a actualizar", example = "1")
            @PathVariable("id") int loanId,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "JSON anidado actualizado del préstamo",
                    required = true,
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            name = "Devolución de Préstamo",
                            value = "{\n" +
                                    "  \"readerId\": \"E22080123\",\n" +
                                    "  \"returnDate\": \"2026-12-01T14:30:00\",\n" +
                                    "  \"comment\": \"Libros devueltos en buen estado\",\n" +
                                    "  \"status\": \"DEVUELTO\",\n" +
                                    "  \"items\": [\n" +
                                    "    {\n" +
                                    "      \"bookId\": 1,\n" +
                                    "      \"quantity\": 1,\n" +
                                    "      \"loanDays\": 7,\n" +
                                    "      \"active\": false\n" +
                                    "    }\n" +
                                    "  ]\n" +
                                    "}"
                    ))
            )
            @RequestBody Loan loan) {
        return loanService.update(loanId, loan)
                .map(updated -> new ResponseEntity<>(updated, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar préstamo", description = "Elimina el préstamo y en cascada sus registros detalle en 'prestamos_libros'.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Préstamo eliminado correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Préstamo no encontrado", content = @Content)
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID numérico del préstamo a eliminar", example = "1")
            @PathVariable("id") int loanId) {
        return loanService.delete(loanId)
                ? new ResponseEntity<>(HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}