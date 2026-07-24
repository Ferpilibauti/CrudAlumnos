package com.bauti.dtos.asignacion;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AsignacionRequestDto(
    @NotNull(message = "El ID del profesor es obligatorio")
    Integer profesorId,
    
    @NotNull(message = "El ID de la comisión es obligatorio")
    Integer comisionId,
    
    @NotBlank(message = "El cargo del docente es obligatorio (ej. Titular, Ayudante)")
    String cargo
) {}