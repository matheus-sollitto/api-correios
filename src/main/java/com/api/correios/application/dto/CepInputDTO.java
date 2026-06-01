package com.api.correios.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CepInputDTO(

        @NotBlank(message = "CEP obrigatório")
        @Pattern(
                regexp = "\\d{8}",
                message = "CEP deve possuir 8 dígitos"
        )
        String cep

){}
