package com.escuelaconductores.api.departamento.mapper;

import com.escuelaconductores.api.departamento.dto.DepartamentoRequestDTO;
import com.escuelaconductores.api.departamento.dto.DepartamentoResponseDTO;
import com.escuelaconductores.api.departamento.entity.Departamento;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DepartamentoMapper {

    private final ModelMapper modelMapper;

    public DepartamentoResponseDTO toDTO(Departamento entity) {
        return modelMapper.map(entity, DepartamentoResponseDTO.class);
    }

    public Departamento toEntity(DepartamentoRequestDTO dto) {
        return modelMapper.map(dto, Departamento.class);
    }

    public void updateEntity(DepartamentoRequestDTO dto, Departamento entity) {
        modelMapper.map(dto, entity);
    }
}
