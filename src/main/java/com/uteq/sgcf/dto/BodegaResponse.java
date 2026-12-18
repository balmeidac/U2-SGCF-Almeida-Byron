
package com.uteq.sgcf.dto;

public record BodegaResponse(
        Long id,
        String codigo,
        String nombre,
        String descripcion,
        String direccion,
        String ciudad,
        String responsable,
        String telefono,
        Double capacidadM2,
        String estado,
        Boolean principal
) {
}
