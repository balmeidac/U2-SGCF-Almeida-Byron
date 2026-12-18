
package com.uteq.sgcf.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record BodegaRequest(

        @NotBlank(message = "El código es obligatorio")
        @Size(max = 20, message = "El código no puede superar 20 caracteres")
        String codigo,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
        String nombre,

        @Size(max = 250, message = "La descripción no puede superar 250 caracteres")
        String descripcion,

        @NotBlank(message = "La dirección es obligatoria")
        String direccion,

        @NotBlank(message = "La ciudad es obligatoria")
        String ciudad,

        @NotBlank(message = "El responsable es obligatorio")
        String responsable,

        @NotBlank(message = "El teléfono es obligatorio")
        @Pattern(regexp = "[0-9]{7,15}",
                message = "El teléfono debe contener entre 7 y 15 dígitos")
        String telefono,

        @NotNull(message = "La capacidad es obligatoria")
        @Positive(message = "La capacidad debe ser mayor que cero")
        Double capacidadM2,

        @NotBlank(message = "El estado es obligatorio")
        @Pattern(regexp = "ACTIVA|INACTIVA",
                message = "El estado debe ser ACTIVA o INACTIVA")
        String estado,

        @NotNull(message = "Debe indicar si es bodega principal")
        Boolean principal

) {
}

