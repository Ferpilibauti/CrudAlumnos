package com.bauti.dtos.profesor;

import jakarta.validation.constraints.NotBlank;

public record ProfesorRequestDto(
    @NotBlank(message = "El nombre y apellido son obligatorios")
    String nYAp,
    
    @NotBlank(message = "El legajo es obligatorio")
    String legajo
) {}