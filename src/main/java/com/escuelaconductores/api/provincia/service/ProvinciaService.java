package com.escuelaconductores.api.provincia.service;

import com.escuelaconductores.api.provincia.dto.ProvinciaRequestDTO;
import com.escuelaconductores.api.provincia.dto.ProvinciaResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProvinciaService {
    Page<ProvinciaResponseDTO> listarTodos(Pageable pageable);
    ProvinciaResponseDTO obtenerPorId(Long id);
    ProvinciaResponseDTO crear(ProvinciaRequestDTO request);
    ProvinciaResponseDTO actualizar(Long id, ProvinciaRequestDTO request);
    void eliminar(Long id);
    List<ProvinciaResponseDTO> buscarPorNombre(String nombre);
}
