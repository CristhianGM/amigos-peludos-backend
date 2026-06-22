package com.cibertec.amigos_peludos.mapper;

import com.cibertec.amigos_peludos.bean.dto.MascotaDto;
import com.cibertec.amigos_peludos.bean.entity.Mascota;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MascotaMapper {

    MascotaDto toDto(Mascota entity);
    Mascota toEntity(MascotaDto dto);
}
