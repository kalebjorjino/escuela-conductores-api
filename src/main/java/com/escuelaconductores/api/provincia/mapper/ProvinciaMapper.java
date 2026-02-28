package com.escuelaconductores.api.provincia.mapper;

import com.escuelaconductores.api.provincia.dto.ProvinciaRequestDTO;
import com.escuelaconductores.api.provincia.dto.ProvinciaResponseDTO;
import com.escuelaconductores.api.provincia.entity.Provincia;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProvinciaMapper {

    private final ModelMapper modelMapper;

    public ProvinciaResponseDTO toDTO(Provincia entity) {
        ProvinciaResponseDTO dto = modelMapper.map(entity, ProvinciaResponseDTO.class);
        // Aseguramos que el ID del departamento se mapee correctamente desde la relación
        if (entity.getDepartamento() != null) {
            dto.setIdDepartamento(entity.getDepartamento().getId());
        }
        return dto;
    }

    public Provincia toEntity(ProvinciaRequestDTO dto) {
        // Ignoramos el seteo automático de la relación Departamento para manejarla en el servicio
        modelMapper.typeMap(ProvinciaRequestDTO.class, Provincia.class)
                .addMappings(mapper -> mapper.skip(Provincia::setDepartamento));
        
        return modelMapper.map(dto, Provincia.class);
    }

    public void updateEntity(ProvinciaRequestDTO dto, Provincia entity) {
        modelMapper.map(dto, entity);
    }
}
