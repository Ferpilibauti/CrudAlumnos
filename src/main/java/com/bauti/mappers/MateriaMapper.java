package com.bauti.mappers;

import com.bauti.dtos.materia.MateriaRequestDto;
import com.bauti.dtos.materia.MateriaResponseDto;
import com.bauti.entities.Materia;
import org.springframework.stereotype.Component;

@Component
public class MateriaMapper {

    public Materia toEntity(MateriaRequestDto dto) {
        if (dto == null) return null;
        Materia materia = new Materia();
        materia.setNombre(dto.nombre());
        materia.setCodigo(dto.codigo());
        materia.setCargaHoraria(dto.cargaHoraria());
        return materia;
    }

    public MateriaResponseDto toResponseDTO(Materia entity) {
        if (entity == null) return null;
        return new MateriaResponseDto(
                entity.getId(),
                entity.getNombre(),
                entity.getCodigo(),
                entity.getCargaHoraria()
        );
    }
}