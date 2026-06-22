package com.cibertec.amigos_peludos.mapper;

import com.cibertec.amigos_peludos.bean.dto.VeterinarioDto;
import com.cibertec.amigos_peludos.bean.entity.Veterinario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VeterinarioMapper {

    VeterinarioDto toDto(Veterinario entity);
    Veterinario toEntity(VeterinarioDto dto);
}
