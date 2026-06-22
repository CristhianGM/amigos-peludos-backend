package com.cibertec.amigos_peludos.mapper;

import com.cibertec.amigos_peludos.bean.dto.AdopcionDto;
import com.cibertec.amigos_peludos.bean.entity.Adopcion;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AdopcionMapper {

    AdopcionDto toDto(Adopcion entity);
    Adopcion toEntity(AdopcionDto dto);
}
