package com.escuelaconductores.api.escuela.mapper;

import com.escuelaconductores.api.escuela.dto.EscuelaReponseDTO;
import com.escuelaconductores.api.escuela.dto.EscuelaRequestDTO;
import com.escuelaconductores.api.escuela.entity.Escuela;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EscuelaMapper {

    private final ModelMapper modelMapper;

    public EscuelaReponseDTO toDTO(Escuela entity) {
        EscuelaReponseDTO dto = modelMapper.map(entity, EscuelaReponseDTO.class);
        if (entity.getDistrito() != null) {
            dto.setIdDistrito(entity.getDistrito().getId());
        }
        return dto;
    }

    public Escuela toEntity(EscuelaRequestDTO dto) {
        modelMapper.typeMap(EscuelaRequestDTO.class, Escuela.class)
                .addMappings(mapper -> mapper.skip(Escuela::setDistrito));
        
        return modelMapper.map(dto, Escuela.class);
    }

    public void updateEntity(EscuelaRequestDTO dto, Escuela entity) {
        modelMapper.map(dto, entity);
    }
}
