package com.bauti.dtos.asignacion;

public record AsignacionResponseDto(
    Integer id,
    Integer profesorId,
    Integer comisionId,
    String cargo
) {}