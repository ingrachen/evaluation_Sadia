package com.eex.domain.useCase;

import com.eex.infrastructure.entity.Account;

import java.util.List;
import java.util.Optional;

public interface AccountUseCase {

    Optional<Account> getAccountById(Integer id);
    List<Account> getAccountsByClientId(Integer clientId);
    Account updateAccountName(Integer accountId, String newName, Integer requesterClientId);
}
