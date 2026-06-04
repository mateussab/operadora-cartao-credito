package com.mateus.operadoracartaocredito.adapters.out;

import com.mateus.operadoracartaocredito.adapters.mapper.ClienteMapper;
import com.mateus.operadoracartaocredito.adapters.out.repositories.ClienteJpaRepository;
import com.mateus.operadoracartaocredito.application.domain.ClienteDomain;
import com.mateus.operadoracartaocredito.porters.out.IClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ClienteRepositoryImpl implements IClienteRepository {

    private final ClienteJpaRepository clienteJpaRepository;
    private final ClienteMapper clienteMapper;

    @Override
    public ClienteDomain salvar(ClienteDomain clienteDomain) {
        return clienteMapper.paraDomain(clienteJpaRepository.save(clienteMapper.paraEntity(clienteDomain)));
    }

    @Override
    public Boolean buscarUsuarioPorEmail(String email) {
        return clienteJpaRepository.existsByEmail(email);
    }

    @Override
    public Optional<ClienteDomain> buscarUsuarioPorCpf(String cpf) {
                                                    //Optional
        return clienteJpaRepository.findByCpf(cpf).map(clienteMapper::paraDomain);
    }
}
