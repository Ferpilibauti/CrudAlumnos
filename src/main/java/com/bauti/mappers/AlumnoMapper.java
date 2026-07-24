package com.bauti.mappers;

import com.bauti.dtos.alumno.AlumnoRequestDto;
import com.bauti.dtos.alumno.AlumnoResponseDto;
import com.bauti.entities.Alumno;
import org.springframework.stereotype.Component;

@Component
public class AlumnoMapper {

    public Alumno toEntity(AlumnoRequestDto dto) {
        if (dto == null) return null;
        Alumno alumno = new Alumno();
        alumno.setNYAp(dto.nYAp());
        alumno.setUniversidad(dto.universidad());
        return alumno;
    }

    public AlumnoResponseDto toResponseDTO(Alumno entity) {
        if (entity == null) return null;
        return new AlumnoResponseDto(
                entity.getId(),
                entity.getNYAp(),
                entity.getUniversidad()
        );
    }
}