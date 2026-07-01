package com.eex.domain.model;

import com.eex.infrastructure.entity.Client;

public record Account(Integer id, String name, Double amount, Integer clientId, Client client) {
}
