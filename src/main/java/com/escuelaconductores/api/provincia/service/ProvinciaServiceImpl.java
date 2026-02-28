package com.escuelaconductores.api.provincia.service;

import com.escuelaconductores.api.departamento.entity.Departamento;
import com.escuelaconductores.api.departamento.repository.DepartamentoRepository;
import com.escuelaconductores.api.provincia.dto.ProvinciaRequestDTO;
import com.escuelaconductores.api.provincia.dto.ProvinciaResponseDTO;
import com.escuelaconductores.api.provincia.entity.Provincia;
import com.escuelaconductores.api.provincia.mapper.ProvinciaMapper;
import com.escuelaconductores.api.provincia.repository.ProvinciaRepository;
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
public class ProvinciaServiceImpl implements ProvinciaService {

    private final ProvinciaRepository repository;
    private final DepartamentoRepository departamentoRepository;
    private final ProvinciaMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public Page<ProvinciaResponseDTO> listarTodos(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public ProvinciaResponseDTO obtenerPorId(Long id) {
        Provincia provincia = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Provincia", "id", id));
        return mapper.toDTO(provincia);
    }

    @Override
    @Transactional
    public ProvinciaResponseDTO crear(ProvinciaRequestDTO request) {
        Provincia provincia = mapper.toEntity(request);
        
        // Asignar Departamento
        if (request.getIdDepartamento() != null) {
            Departamento departamento = departamentoRepository.findById(request.getIdDepartamento())
                    .orElseThrow(() -> new ResourceNotFoundException("Departamento", "id", request.getIdDepartamento()));
            provincia.setDepartamento(departamento);
        }

        return mapper.toDTO(repository.save(provincia));
    }

    @Override
    @Transactional
    public ProvinciaResponseDTO actualizar(Long id, ProvinciaRequestDTO request) {
        Provincia provincia = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Provincia", "id", id));

        mapper.updateEntity(request, provincia);

        if (request.getIdDepartamento() != null) {
            Departamento departamento = departamentoRepository.findById(request.getIdDepartamento())
                    .orElseThrow(() -> new ResourceNotFoundException("Departamento", "id", request.getIdDepartamento()));
            provincia.setDepartamento(departamento);
        }

        return mapper.toDTO(repository.save(provincia));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Provincia", "id", id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProvinciaResponseDTO> buscarPorNombre(String nombre) {
        return repository.findAll().stream()
                .filter(p -> p.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }
}
