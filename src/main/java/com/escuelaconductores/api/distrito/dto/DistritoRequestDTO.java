package com.escuelaconductores.api.distrito.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DistritoRequestDTO {

    @NotBlank(message = "El nombre del distrito es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;

    @NotNull(message = "La provincia es obligatoria")
    @Positive(message = "El ID de la provincia debe ser un número positivo")
    private Long idProvincia;

    @NotNull(message = "El departamento es obligatorio")
    @Positive(message = "El ID del departamento debe ser un número positivo")
    private Long idDepartamento;
}
