package com.bauti.mappers;

import com.bauti.dtos.inscripcion.InscripcionRequestDto;
import com.bauti.dtos.inscripcion.InscripcionResponseDto;
import com.bauti.entities.Alumno;
import com.bauti.entities.Comision;
import com.bauti.entities.Inscripcion;
import org.springframework.stereotype.Component;

@Component
public class InscripcionMapper {

    public Inscripcion toEntity(InscripcionRequestDto dto) {
        if (dto == null) return null;
        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setNotaFinal(dto.notaFinal());
        inscripcion.setEstado(dto.estado());
        
        if (dto.comisionId() != null) {
            Comision comision = new Comision();
            comision.setId(dto.comisionId());
            inscripcion.setComision(comision);
        }
        
        if (dto.alumnoId() != null) {
            Alumno alumno = new Alumno();
            alumno.setId(dto.alumnoId());
            inscripcion.setAlumno(alumno);
        }
        return inscripcion;
    }

    public InscripcionResponseDto toResponseDTO(Inscripcion entity) {
        if (entity == null) return null;
        Integer comisionId = (entity.getComision() != null) ? entity.getComision().getId() : null;
        Integer alumnoId = (entity.getAlumno() != null) ? entity.getAlumno().getId() : null;
        
        return new InscripcionResponseDto(
                entity.getId(),
                entity.getNotaFinal(),
                entity.getEstado(),
                comisionId,
                alumnoId
        );
    }
}