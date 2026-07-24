package com.bauti.mappers;

import com.bauti.dtos.comision.ComisionRequestDto;
import com.bauti.dtos.comision.ComisionResponseDto;
import com.bauti.entities.Comision;
import com.bauti.entities.Materia;
import org.springframework.stereotype.Component;

@Component
public class ComisionMapper {

    public Comision toEntity(ComisionRequestDto dto) {
        if (dto == null) return null;
        Comision comision = new Comision();
        comision.setCicloLectivo(dto.cicloLectivo());
        comision.setCodigoHorarioComision(dto.codigoHorarioComision());
        
        if (dto.materiaId() != null) {
            Materia materia = new Materia();
            materia.setId(dto.materiaId());
            comision.setMateria(materia);
        }
        return comision;
    }

    public ComisionResponseDto toResponseDTO(Comision entity) {
        if (entity == null) return null;
        Integer materiaId = (entity.getMateria() != null) ? entity.getMateria().getId() : null;
        
        return new ComisionResponseDto(
                entity.getId(),
                entity.getCicloLectivo(),
                entity.getCodigoHorarioComision(),
                materiaId
        );
    }
}