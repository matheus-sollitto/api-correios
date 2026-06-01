package com.api.correios.web.controller;

import com.api.correios.application.dto.CepInputDTO;
import com.api.correios.application.navigation.Navigation;
import com.api.correios.application.usecase.CepUseCase;
import jakarta.validation.constraints.Pattern;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

@RestController
@Validated
@RequestMapping("/api/cep")
@RequiredArgsConstructor
public class CepController {

    private final CepUseCase cepUseCase;

    @GetMapping("/{cep}")
    public ResponseEntity<?> buscarCep(
            @PathVariable
            @Pattern(
                    regexp = "\\d{8}",
                    message = "CEP deve conter 8 dígitos"
            )
            String cep
    ) {

        Navigation navigation =
                new Navigation(
                        new CepInputDTO(cep)
                );

        cepUseCase.execute(navigation);

        return ResponseEntity.ok(
                navigation.getResponse()
        );
    }
}