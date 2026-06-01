package com.api.correios.infrastructure.client;

import com.api.correios.application.exception.IntegrationException;
import com.api.correios.domain.model.CepResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class CepClient {

    private final RestClient restClient;

    public CepResponse buscarCep(String cep) {
        try {
            return restClient
                    .get()
                    .uri("https://viacep.com.br/ws/{cep}/json/", cep)
                    .retrieve()
                    .body(CepResponse.class);
        } catch (Exception e) {
            throw new IntegrationException(
                    "Erro interno ao consultar ViaCEP."
            );
        }
    }
}
