package com.eex.domain.useCase;

import com.eex.domain.model.AuthResult;

public interface AuthUseCase {
    AuthResult authenticate(String username, String password);

}
