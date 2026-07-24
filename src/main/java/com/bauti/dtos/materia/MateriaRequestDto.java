package com.bauti.dtos.materia;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MateriaRequestDto(
    @NotBlank(message = "El nombre de la materia es obligatorio")
    String nombre,
    
    @NotNull(message = "El código de materia es obligatorio")
    @Min(value = 1, message = "El código debe ser mayor a 0")
    Integer codigo,
    
    @NotNull(message = "La carga horaria es obligatoria")
    @Min(value = 1, message = "La carga horaria debe ser mayor a 0")
    Integer cargaHoraria
) {}