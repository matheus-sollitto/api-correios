package com.api.correios.domain.model;

public record CepResponse(

        String cep,
        String logradouro,
        String complemento,
        String bairro,
        String localidade,
        String uf,
        Boolean erro

) {
}
