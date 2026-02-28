package com.escuelaconductores.api.distrito.controller;

import com.escuelaconductores.api.distrito.dto.DistritoRequestDTO;
import com.escuelaconductores.api.distrito.dto.DistritoResponseDTO;
import com.escuelaconductores.api.distrito.service.DistritoService;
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
@RequestMapping("/api/v1/distritos")
@RequiredArgsConstructor
@Tag(name = "Distritos", description = "API de gestión de distritos")
public class DistritoController {

    private final DistritoService service;

    @GetMapping
    @Operation(summary = "Listar todos los distritos paginados")
    public ResponseEntity<Page<DistritoResponseDTO>> listar(Pageable pageable) {
        return ResponseEntity.ok(service.listarTodos(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener distrito por ID")
    public ResponseEntity<DistritoResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear nuevo distrito")
    public ResponseEntity<DistritoResponseDTO> crear(@Valid @RequestBody DistritoRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar distrito")
    public ResponseEntity<DistritoResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody DistritoRequestDTO request) {
        return ResponseEntity.ok(service.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar distrito")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar distritos por nombre")
    public ResponseEntity<List<DistritoResponseDTO>> buscar(@RequestParam String nombre) {
        return ResponseEntity.ok(service.buscarPorNombre(nombre));
    }
}
