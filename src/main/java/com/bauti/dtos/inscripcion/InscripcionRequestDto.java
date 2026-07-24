package com.bauti.dtos.inscripcion;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record InscripcionRequestDto(
    @PositiveOrZero(message = "La nota final no puede ser negativa")
    Double notaFinal,
    
    @NotBlank(message = "El estado de la inscripción es obligatorio")
    String estado,
    
    @NotNull(message = "El ID de la comisión es obligatorio")
    Integer comisionId,
    
    @NotNull(message = "El ID del alumno es obligatorio")
    Integer alumnoId
) {}