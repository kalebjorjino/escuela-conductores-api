package com.escuelaconductores.api.escuela.services;

import com.escuelaconductores.api.escuela.dto.EscuelaRequestDTO;
import com.escuelaconductores.api.escuela.dto.EscuelaReponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EscuelaService {
    Page<EscuelaReponseDTO> listarTodos(Pageable pageable);
    EscuelaReponseDTO obtenerPorId(Long id);
    EscuelaReponseDTO crear(EscuelaRequestDTO request);
    EscuelaReponseDTO actualizar(Long id, EscuelaRequestDTO request);
    EscuelaReponseDTO actualizarParcial(Long id, EscuelaRequestDTO request);
    void eliminar(Long id);
    List<EscuelaReponseDTO> buscarPorProcedimiento(String departamento, String provincia, String distrito, String escuela);
    List<EscuelaReponseDTO> buscarGlobal(String termino);
}
