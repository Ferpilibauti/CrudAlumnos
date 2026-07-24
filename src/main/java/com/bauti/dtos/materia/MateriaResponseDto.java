package com.bauti.dtos.materia;

public record MateriaResponseDto(
    Integer id,
    String nombre,
    Integer codigo,
    Integer cargaHoraria
) {}