package com.escuelaconductores.api.departamento.controller;

import com.escuelaconductores.api.departamento.dto.DepartamentoRequestDTO;
import com.escuelaconductores.api.departamento.dto.DepartamentoResponseDTO;
import com.escuelaconductores.api.departamento.service.DepartamentoService;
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
@RequestMapping("/api/v1/departamentos")
@RequiredArgsConstructor
@Tag(name = "Departamentos", description = "API de gestión de departamentos")
public class DepartamentoController {

    private final DepartamentoService service;

    @GetMapping
    @Operation(summary = "Listar todos los departamentos paginados")
    public ResponseEntity<Page<DepartamentoResponseDTO>> listar(Pageable pageable) {
        return ResponseEntity.ok(service.listarTodos(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener departamento por ID")
    public ResponseEntity<DepartamentoResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear nuevo departamento")
    public ResponseEntity<DepartamentoResponseDTO> crear(@Valid @RequestBody DepartamentoRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar departamento")
    public ResponseEntity<DepartamentoResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody DepartamentoRequestDTO request) {
        return ResponseEntity.ok(service.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar departamento")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar departamentos por nombre")
    public ResponseEntity<List<DepartamentoResponseDTO>> buscar(@RequestParam String nombre) {
        return ResponseEntity.ok(service.buscarPorNombre(nombre));
    }
}
