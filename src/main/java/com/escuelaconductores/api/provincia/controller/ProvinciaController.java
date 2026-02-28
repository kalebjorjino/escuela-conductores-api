package com.escuelaconductores.api.provincia.controller;

import com.escuelaconductores.api.provincia.dto.ProvinciaRequestDTO;
import com.escuelaconductores.api.provincia.dto.ProvinciaResponseDTO;
import com.escuelaconductores.api.provincia.service.ProvinciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/provincias")
@RequiredArgsConstructor
@Tag(name = "Provincias", description = "API de gestión de provincias")
public class ProvinciaController {

    private final ProvinciaService service;

    @GetMapping
    @Operation(summary = "Listar todas las provincias paginadas")
    public ResponseEntity<Page<ProvinciaResponseDTO>> listar(Pageable pageable) {
        return ResponseEntity.ok(service.listarTodos(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener provincia por ID")
    public ResponseEntity<ProvinciaResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear nueva provincia")
    public ResponseEntity<ProvinciaResponseDTO> crear(@Valid @RequestBody ProvinciaRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar provincia")
    public ResponseEntity<ProvinciaResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody ProvinciaRequestDTO request) {
        return ResponseEntity.ok(service.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar provincia")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar provincias por nombre")
    public ResponseEntity<List<ProvinciaResponseDTO>> buscar(@RequestParam String nombre) {
        return ResponseEntity.ok(service.buscarPorNombre(nombre));
    }
}
