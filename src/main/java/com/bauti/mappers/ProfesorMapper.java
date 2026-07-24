package com.bauti.mappers;

import com.bauti.dtos.profesor.ProfesorRequestDto;
import com.bauti.dtos.profesor.ProfesorResponseDto;
import com.bauti.entities.Profesor;
import org.springframework.stereotype.Component;

@Component
public class ProfesorMapper {

    public Profesor toEntity(ProfesorRequestDto dto) {
        if (dto == null) return null;
        Profesor profesor = new Profesor();
        profesor.setnYAp(dto.nYAp());
        profesor.setLegajo(dto.legajo());
        return profesor;
    }

    public ProfesorResponseDto toResponseDTO(Profesor entity) {
        if (entity == null) return null;
        return new ProfesorResponseDto(
                entity.getId(),
                entity.getnYAp(),
                entity.getLegajo()
        );
    }
}