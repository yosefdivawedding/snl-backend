package com.snl.ecommerce.model.use_case.error;

import org.springframework.stereotype.Component;

import com.snl.ecommerce.entity.ErrorCollection;
import com.snl.ecommerce.model.repository.ErrorCollectionRepository;
import com.snl.ecommerce.model.use_case.base.UseCase;
import com.snl.ecommerce.model.use_case.base.UseCaseError;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Component
@RequiredArgsConstructor
public class ErrorUseCase extends UseCase<ErrorUseCase.Input, ErrorUseCase.Callback> implements UseCaseError{
    private final ErrorCollectionRepository errorCollectionRepository;

    @Override
    public String getEventName() {
        return this.getClass().getName();
    }

    @Override
    public void run(
        Input input,
        Callback callback
    ) {
//        var event = setupEvent(input);
    }

    public String setupErrorDescription(
        Input input,
        ErrorCollection errorCollection
    ) {
        if(!errorCollection.getIsMapping()) {
            return input.getError().getDescription().toString();
        }

        if(errorCollection.getIsFormat()) {
            return String.format(
                errorCollection.getDescription(), 
                input.getError().getArguments()
            );
        }

        return errorCollection.getDescription();
    }

    @Getter
    @Setter
    public static class Input extends UseCase.Inputs {
        private Error error = new Error();
    }

    @Getter
    @Setter
    public static class Callback extends UseCase.Callbacks {}
}
