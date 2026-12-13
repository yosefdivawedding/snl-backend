package com.snl.ecommerce.model.use_case.base;

import org.springframework.stereotype.Component;

import com.snl.ecommerce.model.use_case.error.ErrorUseCase;

import reactor.core.publisher.MonoSink;

@Component
public class UseCaseService {
    protected ErrorUseCase errorUseCase;

    public UseCaseService(
        ErrorUseCase errorUseCase
    ) {
        this.errorUseCase = errorUseCase;
    }

    public void onError(
        ErrorUseCase.Input input,
        MonoSink<Object> sink
    ) {
        var callback = new ErrorUseCase.Callback();
        callback.setSink(sink);
        errorUseCase.run(input, callback);
    }
}
