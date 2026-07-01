package com.eex.domain.useCase;

import com.eex.infrastructure.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserUseCase {
        Optional<User> getUserById(Integer id);
        List<User> getUsersByClientId(Integer clientId);
}
