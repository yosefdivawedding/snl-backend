package com.snl.ecommerce.model.use_case.base;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.snl.ecommerce.annotation.Exclude;
import com.snl.ecommerce.constant.DefaultValues;
import com.snl.ecommerce.constant.ErrorCodes;
import com.snl.ecommerce.model.base.Session;
import com.snl.ecommerce.model.use_case.error.ErrorUseCase;
import com.snl.ecommerce.model.utility.AnnotationExclusionStrategy;
import com.snl.ecommerce.model.utility.DateConversion;

import lombok.Getter;
import lombok.Setter;
import reactor.core.publisher.MonoSink;

public abstract class UseCase<Input extends UseCase.Inputs, Callback extends UseCase.Callbacks> {
    private final Logger logger = LoggerFactory.getLogger(UseCase.class);

    public abstract String getEventName();

    public abstract void run(
        Input input,
        Callback callback
    );

    public Gson setupGson() {
        return new GsonBuilder()
            .setExclusionStrategies(new AnnotationExclusionStrategy())
            .create();
    }

    public ErrorUseCase.Input setupErrorInput(
        Session session
    ) {
        var error = new Error();
        error.setCode(ErrorCodes.Base.PRIMARY);
        error.setFunctionName(getEventName());

        var input = new ErrorUseCase.Input();
        input.setError(error);
        input.setSession(session);
        return input;
    }

    public ErrorUseCase.Input setupErrorInput(
        Error error,
        Session session
    ) {
        error.setFunctionName(getEventName());

        var input = new ErrorUseCase.Input();
        input.setError(error);
        input.setSession(session);
        return input;
    }

    @Getter
    @Setter
    public static class Event {
        private String id = UUID.randomUUID().toString();
        private String name = DefaultValues.EMPTY_STRING;
        private String date = DateConversion.toISO8601();
        private Session session = new Session();
    }

    @Getter
    @Setter
    public static class Error {
        private String code = ErrorCodes.Base.PRIMARY;
        private Object description = DefaultValues.EMPTY_STRING;
        private String functionName = DefaultValues.EMPTY_STRING;
        private Object[] arguments = new Object[]{};
    }

    @Getter
    @Setter
    public static class Inputs {
        @Exclude
        private Session session = new Session();
    }

    @Getter
    @Setter
    public static class Ouputs {
        @Exclude
        private Session session = new Session();
    }

    @Getter
    @Setter
    public static class Callbacks {
        private transient MonoSink<Object> sink;
    }
}
