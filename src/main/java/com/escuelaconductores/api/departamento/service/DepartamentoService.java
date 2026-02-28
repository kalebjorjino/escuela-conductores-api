package com.escuelaconductores.api.departamento.service;

import com.escuelaconductores.api.departamento.dto.DepartamentoRequestDTO;
import com.escuelaconductores.api.departamento.dto.DepartamentoResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface DepartamentoService {
    Page<DepartamentoResponseDTO> listarTodos(Pageable pageable);
    DepartamentoResponseDTO obtenerPorId(Long id);
    DepartamentoResponseDTO crear(DepartamentoRequestDTO request);
    DepartamentoResponseDTO actualizar(Long id, DepartamentoRequestDTO request);
    void eliminar(Long id);
    List<DepartamentoResponseDTO> buscarPorNombre(String nombre);
}
