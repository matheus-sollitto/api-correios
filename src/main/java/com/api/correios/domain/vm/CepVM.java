package com.api.correios.domain.vm;

import lombok.Builder;

@Builder
public record CepVM(

        String cep,
        String logradouro,
        String bairro,
        String cidade,
        String uf

) {
}
