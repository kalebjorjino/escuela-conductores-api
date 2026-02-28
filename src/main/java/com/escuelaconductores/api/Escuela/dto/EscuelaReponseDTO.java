package com.escuelaconductores.api.escuela.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EscuelaReponseDTO {

    private Long id;
    private String ruc;
    private String nombreEstablecimiento;
    private String direccion;
    private String estado;
    private Long idDistrito;
    private String correo;
    private String telefono;
    private LocalDateTime fechaRegistro;
}
