package com.bauti.dtos.comision;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ComisionRequestDto(
    @NotBlank(message = "El ciclo lectivo es obligatorio")
    String cicloLectivo,
    
    @NotNull(message = "El código de horario es obligatorio")
    Integer codigoHorarioComision,
    
    @NotNull(message = "El ID de la materia es obligatorio")
    Integer materiaId
) {}