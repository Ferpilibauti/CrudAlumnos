package com.bauti.mappers;

import com.bauti.dtos.asignacion.AsignacionRequestDto;
import com.bauti.dtos.asignacion.AsignacionResponseDto;
import com.bauti.entities.AsignacionDocente;
import com.bauti.entities.Comision;
import com.bauti.entities.Profesor;
import org.springframework.stereotype.Component;

@Component
public class AsignacionMapper {

    public AsignacionDocente toEntity(AsignacionRequestDto dto) {
        if (dto == null) return null;
        AsignacionDocente asignacion = new AsignacionDocente();
        asignacion.setCargo(dto.cargo());
        
        if (dto.profesorId() != null) {
            Profesor profesor = new Profesor();
            profesor.setId(dto.profesorId());
            asignacion.setProfesor(profesor);
        }
        
        if (dto.comisionId() != null) {
            Comision comision = new Comision();
            comision.setId(dto.comisionId());
            asignacion.setComision(comision);
        }
        return asignacion;
    }

    public AsignacionResponseDto toResponseDTO(AsignacionDocente entity) {
        if (entity == null) return null;
        Integer profesorId = (entity.getProfesor() != null) ? entity.getProfesor().getId() : null;
        Integer comisionId = (entity.getComision() != null) ? entity.getComision().getId() : null;
        
        return new AsignacionResponseDto(
                entity.getId(),
                profesorId,
                comisionId,
                entity.getCargo()
        );
    }
}