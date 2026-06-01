package com.api.correios.application.usecase;

import com.api.correios.application.navigation.Navigation;
import com.api.correios.application.strategy.interfaces.BuscaCepStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CepUseCase {

    private final BuscaCepStrategy buscaCepStrategy;

    public void execute(Navigation navigation) {
        buscaCepStrategy.execute(navigation);
    }
}
