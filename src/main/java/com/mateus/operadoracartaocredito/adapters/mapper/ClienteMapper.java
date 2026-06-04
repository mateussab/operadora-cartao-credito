package com.mateus.operadoracartaocredito.adapters.mapper;

import com.mateus.operadoracartaocredito.adapters.in.dto.request.ClienteRequestDTO;
import com.mateus.operadoracartaocredito.adapters.in.dto.response.ClienteResponseDTO;
import com.mateus.operadoracartaocredito.adapters.out.entities.CartaoEntity;
import com.mateus.operadoracartaocredito.adapters.out.entities.ClienteEntity;
import com.mateus.operadoracartaocredito.application.domain.CartaoDomain;
import com.mateus.operadoracartaocredito.application.domain.ClienteDomain;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    ClienteEntity paraEntity(ClienteDomain clienteDomain);

    ClienteDomain paraDomain(ClienteEntity clienteEntity);

    @Mapping(target = "cartao", expression = "java(toCartaoEntity(cliente))")
    ClienteDomain toDomain(ClienteRequestDTO cliente);

    ClienteResponseDTO toResponse(ClienteDomain cliente);

    @Mapping(source = "dataVencimentoFatura", target = "dataVencimentoFatura")
    CartaoDomain toCartaoDomain(ClienteRequestDTO clienteRequestDTO);
}
