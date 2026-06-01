package com.api.correios.application.strategy;

import com.api.correios.application.dto.CepInputDTO;
import com.api.correios.application.exception.CepNotFoundException;
import com.api.correios.application.navigation.Navigation;
import com.api.correios.application.strategy.interfaces.BuscaCepStrategy;
import com.api.correios.domain.vm.CepVM;
import com.api.correios.infrastructure.client.CepClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BuscaCepStrategyImpl
        implements BuscaCepStrategy {

    private final CepClient cepClient;

    @Override
    public void execute(
            Navigation navigation
    ) {

        CepInputDTO dto =
                navigation.getRequest(CepInputDTO.class);

        var response =
                cepClient.buscarCep(dto.cep());

        if (Boolean.TRUE.equals(response.erro())) {
            throw new CepNotFoundException();
        }

        CepVM vm = CepVM.builder()
                .cep(response.cep())
                .logradouro(response.logradouro())
                .bairro(response.bairro())
                .cidade(response.localidade())
                .uf(response.uf())
                .build();

        navigation.setResponse(vm);
    }
}