package com.escuelaconductores.api.departamento.service;

import com.escuelaconductores.api.departamento.dto.DepartamentoRequestDTO;
import com.escuelaconductores.api.departamento.dto.DepartamentoResponseDTO;
import com.escuelaconductores.api.departamento.entity.Departamento;
import com.escuelaconductores.api.departamento.mapper.DepartamentoMapper;
import com.escuelaconductores.api.departamento.repository.DepartamentoRepository;
import com.escuelaconductores.api.exceptions.BusinessException;
import com.escuelaconductores.api.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartamentoServiceImpl implements DepartamentoService {

    private final DepartamentoRepository repository;
    private final DepartamentoMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public Page<DepartamentoResponseDTO> listarTodos(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public DepartamentoResponseDTO obtenerPorId(Long id) {
        Departamento departamento = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Departamento", "id", id));
        return mapper.toDTO(departamento);
    }

    @Override
    @Transactional
    public DepartamentoResponseDTO crear(DepartamentoRequestDTO request) {
        // Validación de negocio: Nombre duplicado (asumiendo que existe el método en repo, si no, lo agregamos)
        // Para simplificar y no romper compilación si no existe, usamos stream (no óptimo para muchos datos, pero funcional aquí)
        boolean existe = repository.findAll().stream()
                .anyMatch(d -> d.getNombre().equalsIgnoreCase(request.getNombre()));
        
        if (existe) {
            throw new BusinessException("Ya existe un departamento con el nombre: " + request.getNombre());
        }

        Departamento departamento = mapper.toEntity(request);
        return mapper.toDTO(repository.save(departamento));
    }

    @Override
    @Transactional
    public DepartamentoResponseDTO actualizar(Long id, DepartamentoRequestDTO request) {
        Departamento departamento = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Departamento", "id", id));
        
        // Validar duplicado solo si el nombre cambia
        if (!departamento.getNombre().equalsIgnoreCase(request.getNombre())) {
             boolean existe = repository.findAll().stream()
                .anyMatch(d -> d.getNombre().equalsIgnoreCase(request.getNombre()));
             if (existe) {
                 throw new BusinessException("Ya existe un departamento con el nombre: " + request.getNombre());
             }
        }

        mapper.updateEntity(request, departamento);
        return mapper.toDTO(repository.save(departamento));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Departamento", "id", id);
        }
        // Aquí se podría validar si tiene provincias asociadas antes de borrar
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartamentoResponseDTO> buscarPorNombre(String nombre) {
        return repository.findAll().stream()
                .filter(d -> d.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }
}
