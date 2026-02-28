package com.escuelaconductores.api.escuela.services;

import com.escuelaconductores.api.distrito.entity.Distrito;
import com.escuelaconductores.api.distrito.repository.DistritoRepository;
import com.escuelaconductores.api.escuela.dto.EscuelaReponseDTO;
import com.escuelaconductores.api.escuela.dto.EscuelaRequestDTO;
import com.escuelaconductores.api.escuela.entity.Escuela;
import com.escuelaconductores.api.escuela.mapper.EscuelaMapper;
import com.escuelaconductores.api.escuela.repository.EscuelaRepository;
import com.escuelaconductores.api.exceptions.BusinessException;
import com.escuelaconductores.api.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EscuelaServiceImpl implements EscuelaService {

    private final EscuelaRepository repository;
    private final DistritoRepository distritoRepository;
    private final EscuelaMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public Page<EscuelaReponseDTO> listarTodos(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public EscuelaReponseDTO obtenerPorId(Long id) {
        Escuela escuela = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Escuela", "id", id));
        return mapper.toDTO(escuela);
    }

    @Override
    @Transactional
    public EscuelaReponseDTO crear(EscuelaRequestDTO request) {
        if (repository.findAll().stream().anyMatch(e -> e.getRuc().equals(request.getRuc()))) {
            throw new BusinessException("Ya existe una escuela con el RUC: " + request.getRuc());
        }

        if (!distritoRepository.existsById(request.getIdDistrito())) {
            throw new ResourceNotFoundException("Distrito", "id", request.getIdDistrito());
        }

        repository.insertarEscuela(
                request.getRuc(),
                request.getNombreEstablecimiento(),
                request.getDireccion(),
                request.getIdDistrito(),
                request.getCorreo(),
                request.getTelefono(),
                request.getEstado() != null ? request.getEstado() : "Con autorización"
        );

        return repository.findAll().stream()
                .filter(e -> e.getRuc().equals(request.getRuc()))
                .findFirst()
                .map(mapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Error al recuperar la escuela recién creada"));
    }

    @Override
    @Transactional
    public EscuelaReponseDTO actualizar(Long id, EscuelaRequestDTO request) {
        Escuela escuela = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Escuela", "id", id));

        if (!escuela.getRuc().equals(request.getRuc())) {
             if (repository.findAll().stream().anyMatch(e -> e.getRuc().equals(request.getRuc()))) {
                throw new BusinessException("Ya existe una escuela con el RUC: " + request.getRuc());
            }
        }

        mapper.updateEntity(request, escuela);

        if (request.getIdDistrito() != null) {
            Distrito distrito = distritoRepository.findById(request.getIdDistrito())
                    .orElseThrow(() -> new ResourceNotFoundException("Distrito", "id", request.getIdDistrito()));
            escuela.setDistrito(distrito);
        }

        return mapper.toDTO(repository.save(escuela));
    }

    @Override
    @Transactional
    public EscuelaReponseDTO actualizarParcial(Long id, EscuelaRequestDTO request) {
        Escuela escuela = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Escuela", "id", id));

        if (request.getRuc() != null && !escuela.getRuc().equals(request.getRuc())) {
             if (repository.findAll().stream().anyMatch(e -> e.getRuc().equals(request.getRuc()))) {
                throw new BusinessException("Ya existe una escuela con el RUC: " + request.getRuc());
            }
            escuela.setRuc(request.getRuc());
        }
        
        if (request.getNombreEstablecimiento() != null) escuela.setNombreEstablecimiento(request.getNombreEstablecimiento());
        if (request.getDireccion() != null) escuela.setDireccion(request.getDireccion());
        if (request.getEstado() != null) escuela.setEstado(request.getEstado());

        if (request.getIdDistrito() != null) {
            Distrito distrito = distritoRepository.findById(request.getIdDistrito())
                    .orElseThrow(() -> new ResourceNotFoundException("Distrito", "id", request.getIdDistrito()));
            escuela.setDistrito(distrito);
        }

        if (request.getCorreo() != null) escuela.setCorreo(request.getCorreo());
        if (request.getTelefono() != null) escuela.setTelefono(request.getTelefono());

        return mapper.toDTO(repository.save(escuela));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Escuela", "id", id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EscuelaReponseDTO> buscarPorProcedimiento(String departamento, String provincia, String distrito, String escuela) {
        List<Escuela> resultados = repository.buscarAvanzado(departamento, provincia, distrito, escuela);
        return resultados.stream().map(mapper::toDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<EscuelaReponseDTO> buscarGlobal(String termino) {
        List<Escuela> resultados = repository.buscarGlobal(termino);
        return resultados.stream().map(mapper::toDTO).collect(Collectors.toList());
    }
}
