package com.cibertec.amigos_peludos.mapper;

import com.cibertec.amigos_peludos.bean.dto.DuenoDto;
import com.cibertec.amigos_peludos.bean.entity.Dueno;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DuenoMapper {

    DuenoDto toDto(Dueno entity);
    Dueno toEntity(DuenoDto dto);
}
