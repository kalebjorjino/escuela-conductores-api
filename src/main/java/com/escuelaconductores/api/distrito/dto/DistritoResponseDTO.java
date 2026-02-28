package com.escuelaconductores.api.distrito.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DistritoResponseDTO {

    private Long id;
    private String nombre;
    
    // Datos de la Provincia
    private Long idProvincia;
    private String nombreProvincia;
    
    // Datos del Departamento (Transitivo)
    private Long idDepartamento;
    private String nombreDepartamento;
}
