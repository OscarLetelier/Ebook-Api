package com.example.ebook_api.controller;

import com.example.ebook_api.model.Libro;
import com.example.ebook_api.service.LibroService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/libros")
@Tag(name = "Gestión de Libros", description = "API para las operaciones CRUD de libros electrónicos")
public class LibroController {

    @Autowired
    private LibroService libroService;


    // Obtener Todos Los Libros
    @Operation(summary = "Obtener todos los libros", description = "Devuelve una lista de todos los libros electrónicos.")
    @ApiResponse(responseCode = "200", description = "Lista de libros obtenida exitosamente")
    @GetMapping
    public List<Libro> obtenerTodos() {
        return libroService.obtenerTodosLosLibros();
    }


    // Obtener Libros por Id
    @Operation(summary = "Obtener un libro por ID", description = "Devuelve un libro específico buscando por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Libro encontrado"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(
            @Parameter(description = "ID del libro a buscar") @PathVariable Long id) {

        return libroService.obtenerLibroPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }



    // Crear Libro
    @Operation(summary = "Crear un nuevo libro", description = "Registra un nuevo libro electrónico en la base de datos.")
    @ApiResponse(responseCode = "201", description = "Libro creado exitosamente")
    @PostMapping
    public ResponseEntity<Libro> crearLibro(@RequestBody Libro libro) {
        Libro nuevoLibro = libroService.guardarLibro(libro);
        return ResponseEntity.status(201).body(nuevoLibro);
    }



    // Actualizar Libro por Id
    @Operation(summary = "Actualizar un libro existente", description = "Actualiza los datos de un libro por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Libro actualizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizarLibro(
            @Parameter(description = "ID del libro a actualizar") @PathVariable Long id,
            @RequestBody Libro libroDetalles) {

        try {
            Libro libroActualizado = libroService.actualizarLibro(id, libroDetalles);
            return ResponseEntity.ok(libroActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }



    // Elimianr Libro por Id
    @Operation(summary = "Eliminar un libro", description = "Elimina un libro de la base de datos por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Libro eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(
            @Parameter(description = "ID del libro a eliminar") @PathVariable Long id) {

        try {
            libroService.eliminarLibro(id);
            return ResponseEntity.noContent().build(); // 204 No Content
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
