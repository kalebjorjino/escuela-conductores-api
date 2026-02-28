package com.escuelaconductores.api.escuela.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EscuelaRequestDTO {

    @NotBlank(message = "El RUC es obligatorio")
    @Size(min = 11, max = 11, message = "El RUC debe tener exactamente 11 caracteres")
    @Pattern(regexp = "\\d+", message = "El RUC debe contener solo números")
    private String ruc;

    @NotBlank(message = "El nombre del establecimiento es obligatorio")
    @Size(max = 255, message = "El nombre no puede exceder los 255 caracteres")
    private String nombreEstablecimiento;

    @NotBlank(message = "La dirección es obligatoria")
    private String direccion;

    private String estado;

    @NotNull(message = "El ID del distrito es obligatorio")
    private Long idDistrito;

    @Email(message = "El formato del correo electrónico no es válido")
    private String correo;

    @Pattern(regexp = "\\d+", message = "El teléfono debe contener solo números")
    private String telefono;

    private LocalDateTime fechaRegistro;
}
