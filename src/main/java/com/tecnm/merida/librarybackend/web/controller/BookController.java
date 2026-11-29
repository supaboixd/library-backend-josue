package com.tecnm.merida.librarybackend.web.controller;

import com.tecnm.merida.librarybackend.domain.Book;
import com.tecnm.merida.librarybackend.domain.service.BookService;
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
@RequestMapping("/books")
@Tag(name = "Libros", description = "Gestión del inventario de libros de la biblioteca")
@SecurityRequirement(name = "bearerAuth")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    @Operation(summary = "Listar todos los libros", description = "Devuelve el catálogo completo de libros disponibles y registrados.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Catálogo de libros obtenido correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Recurso no encontrado", content = @Content)
    })
    public ResponseEntity<List<Book>> getAll() {
        return new ResponseEntity<>(bookService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener libro por ID", description = "Consulta el detalle de un libro mediante su identificador único.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Libro encontrado"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado con el ID proporcionado", content = @Content)
    })
    public ResponseEntity<Book> getBook(
            @Parameter(description = "ID numérico del libro", example = "1")
            @PathVariable("id") int bookId) {
        return bookService.getBook(bookId)
                .map(book -> new ResponseEntity<>(book, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/category/{categoryId}")
    @Operation(summary = "Listar libros por categoría", description = "Filtra los libros pertenecientes a una categoría específica ordenados alfabéticamente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Libros filtrados correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "No se encontraron libros para la categoría indicada", content = @Content)
    })
    public ResponseEntity<List<Book>> getByCategory(
            @Parameter(description = "ID de la categoría", example = "1")
            @PathVariable("categoryId") int categoryId) {
        return bookService.getByCategory(categoryId)
                .filter(books -> !books.isEmpty())
                .map(books -> new ResponseEntity<>(books, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    @Operation(summary = "Registrar nuevo libro", description = "Agrega un nuevo libro al inventario asociándolo a una categoría existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Libro registrado exitosamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Categoría asociada no encontrada", content = @Content)
    })
    public ResponseEntity<Book> save(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del libro a registrar",
                    required = true,
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            name = "Libro Clean Code",
                            value = "{\"title\": \"Clean Code\", \"author\": \"Robert C. Martin\", \"isbn\": \"978-0132350884\", \"categoryId\": 1, \"stock\": 5, \"active\": true}"
                    ))
            )
            @RequestBody Book book) {
        return new ResponseEntity<>(bookService.save(book), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar libro", description = "Actualiza los datos y existencias de un libro registrado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Libro actualizado correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado", content = @Content)
    })
    public ResponseEntity<Book> update(
            @Parameter(description = "ID del libro a modificar", example = "1")
            @PathVariable("id") int bookId,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos actualizados del libro",
                    required = true,
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            name = "Actualizar Stock de Libro",
                            value = "{\"title\": \"Clean Code (Edición Revisada)\", \"author\": \"Robert C. Martin\", \"isbn\": \"978-0132350884\", \"categoryId\": 1, \"stock\": 8, \"active\": true}"
                    ))
            )
            @RequestBody Book book) {
        return bookService.update(bookId, book)
                .map(updated -> new ResponseEntity<>(updated, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar libro", description = "Elimina un libro del catálogo si no forma parte de préstamos registrados.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Libro eliminado correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado: token JWT ausente o inválido", content = @Content),
            @ApiResponse(responseCode = "403", description = "Acceso denegado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado", content = @Content)
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID del libro a eliminar", example = "1")
            @PathVariable("id") int bookId) {
        return bookService.delete(bookId)
                ? new ResponseEntity<>(HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}