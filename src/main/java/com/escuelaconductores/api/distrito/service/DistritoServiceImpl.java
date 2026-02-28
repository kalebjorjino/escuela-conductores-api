package com.escuelaconductores.api.distrito.service;

import com.escuelaconductores.api.distrito.dto.DistritoRequestDTO;
import com.escuelaconductores.api.distrito.dto.DistritoResponseDTO;
import com.escuelaconductores.api.distrito.entity.Distrito;
import com.escuelaconductores.api.distrito.mapper.DistritoMapper;
import com.escuelaconductores.api.distrito.repository.DistritoRepository;
import com.escuelaconductores.api.provincia.entity.Provincia;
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
public class DistritoServiceImpl implements DistritoService {

    private final DistritoRepository repository;
    private final ProvinciaRepository provinciaRepository;
    private final DistritoMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public Page<DistritoResponseDTO> listarTodos(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public DistritoResponseDTO obtenerPorId(Long id) {
        Distrito distrito = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Distrito", "id", id));
        return mapper.toDTO(distrito);
    }

    @Override
    @Transactional
    public DistritoResponseDTO crear(DistritoRequestDTO request) {
        Distrito distrito = mapper.toEntity(request);
        
        // Buscar y asignar la entidad Provincia
        Provincia provincia = provinciaRepository.findById(request.getIdProvincia())
                .orElseThrow(() -> new ResourceNotFoundException("Provincia", "id", request.getIdProvincia()));
        
        distrito.setProvincia(provincia);

        return mapper.toDTO(repository.save(distrito));
    }

    @Override
    @Transactional
    public DistritoResponseDTO actualizar(Long id, DistritoRequestDTO request) {
        Distrito distrito = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Distrito", "id", id));

        mapper.updateEntity(request, distrito);

        if (request.getIdProvincia() != null) {
            Provincia provincia = provinciaRepository.findById(request.getIdProvincia())
                    .orElseThrow(() -> new ResourceNotFoundException("Provincia", "id", request.getIdProvincia()));
            distrito.setProvincia(provincia);
        }

        return mapper.toDTO(repository.save(distrito));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Distrito", "id", id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DistritoResponseDTO> buscarPorNombre(String nombre) {
        return repository.findAll().stream()
                .filter(d -> d.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }
}
