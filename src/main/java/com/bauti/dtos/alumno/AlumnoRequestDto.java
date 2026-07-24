package com.bauti.dtos.alumno;

import jakarta.validation.constraints.NotBlank;

public record AlumnoRequestDto(
    @NotBlank(message = "El nombre y apellido son obligatorios")
    String nYAp,
    
    @NotBlank(message = "La universidad es obligatoria (ej. UNLAM)")
    String universidad
) {}