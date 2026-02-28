package com.escuelaconductores.api.provincia.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProvinciaResponseDTO {

    private Long id;
    private String nombre;
    private Long idDepartamento;
}
