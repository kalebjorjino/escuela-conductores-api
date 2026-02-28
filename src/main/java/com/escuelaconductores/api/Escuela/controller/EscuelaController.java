package com.escuelaconductores.api.escuela.controller;

import com.escuelaconductores.api.escuela.dto.EscuelaReponseDTO;
import com.escuelaconductores.api.escuela.dto.EscuelaRequestDTO;
import com.escuelaconductores.api.escuela.services.EscuelaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/v1/escuelas")
@RequiredArgsConstructor
@Tag(name = "Escuelas", description = "API de gestión de escuelas de conductores con HATEOAS")
@SecurityRequirement(name = "basicAuth")
public class EscuelaController {

    private static final Logger logger = LoggerFactory.getLogger(EscuelaController.class);
    private final EscuelaService service;

    @GetMapping
    @Operation(summary = "Listar todas las escuelas con paginación, ordenamiento y HATEOAS")
    public ResponseEntity<PagedModel<EntityModel<EscuelaReponseDTO>>> listar(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ?
                Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));

        Page<EscuelaReponseDTO> escuelasPage = service.listarTodos(pageable);

        List<EntityModel<EscuelaReponseDTO>> escuelasConLinks = escuelasPage.getContent().stream()
                .map(this::agregarLinksHATEOAS)
                .collect(Collectors.toList());

        PagedModel.PageMetadata metadata = new PagedModel.PageMetadata(
                escuelasPage.getSize(),
                escuelasPage.getNumber(),
                escuelasPage.getTotalElements(),
                escuelasPage.getTotalPages()
        );

        PagedModel<EntityModel<EscuelaReponseDTO>> pagedModel =
                PagedModel.of(escuelasConLinks, metadata);

        pagedModel.add(linkTo(methodOn(EscuelaController.class)
                .listar(page, size, sortBy, direction)).withSelfRel());

        return ResponseEntity.ok(pagedModel);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una escuela por su ID con HATEOAS")
    public ResponseEntity<EntityModel<EscuelaReponseDTO>> obtenerPorId(@PathVariable Long id) {
        EscuelaReponseDTO escuela = service.obtenerPorId(id);
        return ResponseEntity.ok(agregarLinksHATEOAS(escuela));
    }

    @PostMapping
    @Operation(summary = "Crear una nueva escuela mediante procedimiento almacenado")
    public ResponseEntity<EntityModel<EscuelaReponseDTO>> crear(@Valid @RequestBody EscuelaRequestDTO request) {
        EscuelaReponseDTO escuela = service.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(agregarLinksHATEOAS(escuela));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar completamente una escuela existente")
    public ResponseEntity<EntityModel<EscuelaReponseDTO>> actualizar(@PathVariable Long id, @Valid @RequestBody EscuelaRequestDTO request) {
        EscuelaReponseDTO escuela = service.actualizar(id, request);
        return ResponseEntity.ok(agregarLinksHATEOAS(escuela));
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Actualización parcial de una escuela")
    public ResponseEntity<EntityModel<EscuelaReponseDTO>> actualizarParcial(@PathVariable Long id, @RequestBody EscuelaRequestDTO request) {
        EscuelaReponseDTO escuela = service.actualizarParcial(id, request);
        return ResponseEntity.ok(agregarLinksHATEOAS(escuela));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una escuela")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    @Operation(summary = "Búsqueda Avanzada: Filtros combinados (Departamento, Provincia, Distrito, Nombre)")
    public ResponseEntity<List<EntityModel<EscuelaReponseDTO>>> buscar(
            @Parameter(description = "Nombre del departamento") @RequestParam(required = false) String departamento,
            @Parameter(description = "Nombre de la provincia") @RequestParam(required = false) String provincia,
            @Parameter(description = "Nombre del distrito") @RequestParam(required = false) String distrito,
            @Parameter(description = "Nombre de la escuela") @RequestParam(required = false) String escuela) {
        
        logger.info("Búsqueda Avanzada. Params: depto='{}', prov='{}', dist='{}', escuela='{}'", 
                departamento, provincia, distrito, escuela);

        List<EscuelaReponseDTO> escuelas = service.buscarPorProcedimiento(departamento, provincia, distrito, escuela);
        
        List<EntityModel<EscuelaReponseDTO>> escuelasConLinks = escuelas.stream()
                .map(this::agregarLinksHATEOAS)
                .collect(Collectors.toList());
        return ResponseEntity.ok(escuelasConLinks);
    }

    @GetMapping("/buscar-global")
    @Operation(summary = "Búsqueda Global: Busca un término en Nombre, RUC o Dirección")
    public ResponseEntity<List<EntityModel<EscuelaReponseDTO>>> buscarGlobal(
            @Parameter(description = "Término a buscar") @RequestParam String termino) {
        
        logger.info("Búsqueda Global. Término: '{}'", termino);

        List<EscuelaReponseDTO> escuelas = service.buscarGlobal(termino);
        
        List<EntityModel<EscuelaReponseDTO>> escuelasConLinks = escuelas.stream()
                .map(this::agregarLinksHATEOAS)
                .collect(Collectors.toList());
        return ResponseEntity.ok(escuelasConLinks);
    }

    private EntityModel<EscuelaReponseDTO> agregarLinksHATEOAS(EscuelaReponseDTO escuela) {
        EntityModel<EscuelaReponseDTO> resource = EntityModel.of(escuela);
        resource.add(linkTo(methodOn(EscuelaController.class).obtenerPorId(escuela.getId())).withSelfRel());
        resource.add(linkTo(methodOn(EscuelaController.class).listar(0, 10, "id", "asc")).withRel("all-escuelas"));
        return resource;
    }
}
