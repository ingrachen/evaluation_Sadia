package com.eex.domain.useCase;

import com.eex.infrastructure.entity.Client;

import java.util.Optional;

public interface ClientUseCase {
    Optional<Client> getClientById(Integer id);

}
