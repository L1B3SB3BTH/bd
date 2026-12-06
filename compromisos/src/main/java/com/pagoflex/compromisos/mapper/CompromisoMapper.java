package com.pagoflex.compromisos.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.pagoflex.compromisos.dto.CompromisoRequestDTO;
import com.pagoflex.compromisos.dto.CompromisoResponseDTO;
import com.pagoflex.compromisos.model.Compromiso;

@Mapper(componentModel = "spring")
public interface CompromisoMapper {
    @Mapping(target = "compromisoId", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "fechaCambioEstado", ignore = true)
    @Mapping(target = "fechaRegistro", ignore = true)
    @Mapping(target = "folio", ignore = true)
    Compromiso toEntity(CompromisoRequestDTO dto);

    CompromisoResponseDTO toDTO(Compromiso entity);
}
