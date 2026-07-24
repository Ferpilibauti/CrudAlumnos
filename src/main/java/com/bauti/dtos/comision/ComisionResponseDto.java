package com.bauti.dtos.comision;

public record ComisionResponseDto(
    Integer id,
    String cicloLectivo,
    Integer codigoHorarioComision,
    Integer materiaId
) {}