package com.mateus.operadoracartaocredito.adapters.in;

import com.mateus.operadoracartaocredito.application.domain.ClienteDomain;

public interface IClienteService {

    ClienteDomain solicitarCartao(ClienteDomain cliente);

    ClienteDomain buscarPorCpf(String cpf);
}
