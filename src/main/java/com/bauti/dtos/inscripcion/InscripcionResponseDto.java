package com.bauti.dtos.inscripcion;

public record InscripcionResponseDto(
    Integer id,
    Double notaFinal,
    String estado,
    Integer comisionId,
    Integer alumnoId
) {}