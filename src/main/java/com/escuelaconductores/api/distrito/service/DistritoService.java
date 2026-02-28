package com.escuelaconductores.api.distrito.service;

import com.escuelaconductores.api.distrito.dto.DistritoRequestDTO;
import com.escuelaconductores.api.distrito.dto.DistritoResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface DistritoService {
    Page<DistritoResponseDTO> listarTodos(Pageable pageable);
    DistritoResponseDTO obtenerPorId(Long id);
    DistritoResponseDTO crear(DistritoRequestDTO request);
    DistritoResponseDTO actualizar(Long id, DistritoRequestDTO request);
    void eliminar(Long id);
    List<DistritoResponseDTO> buscarPorNombre(String nombre);
}
