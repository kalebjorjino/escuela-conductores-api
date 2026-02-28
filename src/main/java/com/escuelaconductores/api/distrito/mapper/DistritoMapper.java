package com.escuelaconductores.api.distrito.mapper;

import com.escuelaconductores.api.distrito.dto.DistritoRequestDTO;
import com.escuelaconductores.api.distrito.dto.DistritoResponseDTO;
import com.escuelaconductores.api.distrito.entity.Distrito;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DistritoMapper {

    private final ModelMapper modelMapper;

    public DistritoResponseDTO toDTO(Distrito entity) {
        DistritoResponseDTO dto = modelMapper.map(entity, DistritoResponseDTO.class);
        
        if (entity.getProvincia() != null) {
            // Mapear datos de Provincia
            dto.setIdProvincia(entity.getProvincia().getId());
            dto.setNombreProvincia(entity.getProvincia().getNombre());
            
            // Mapear datos de Departamento (a través de Provincia)
            if (entity.getProvincia().getDepartamento() != null) {
                dto.setIdDepartamento(entity.getProvincia().getDepartamento().getId());
                dto.setNombreDepartamento(entity.getProvincia().getDepartamento().getNombre());
            }
        }
        return dto;
    }

    public Distrito toEntity(DistritoRequestDTO dto) {
        // Ignoramos la relación provincia aquí, se setea en el servicio
        modelMapper.typeMap(DistritoRequestDTO.class, Distrito.class)
                .addMappings(mapper -> mapper.skip(Distrito::setProvincia));
        
        return modelMapper.map(dto, Distrito.class);
    }

    public void updateEntity(DistritoRequestDTO dto, Distrito entity) {
        modelMapper.map(dto, entity);
    }
}
