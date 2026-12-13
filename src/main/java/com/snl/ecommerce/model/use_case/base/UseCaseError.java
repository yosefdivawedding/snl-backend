package com.snl.ecommerce.model.use_case.base;

import com.neovisionaries.i18n.LanguageCode;
import com.snl.ecommerce.constant.ErrorCodes;
import com.snl.ecommerce.constant.ErrorMessages;
import com.snl.ecommerce.entity.ErrorCollection;
import com.snl.ecommerce.model.base.Session;

public interface UseCaseError {

    default String getCode(String code) {
        if (code.isEmpty()) {
            return ErrorCodes.Base.PRIMARY;
        }

        return code;
    }

    default String getTitle(Session session) {
        return session.getLanguage().equalsIgnoreCase(LanguageCode.en.name())
            ? ErrorMessages.Primary.Title.ENGLISH
            : ErrorMessages.Primary.Title.BAHASA;
    }

    default String getDescription(Session session) {
        return session.getLanguage().equalsIgnoreCase(LanguageCode.en.name())
            ? ErrorMessages.Primary.Description.ENGLISH
            : ErrorMessages.Primary.Description.BAHASA;
    }

    default ErrorCollection setupErrorCollection(Session session) {
        var error = new ErrorCollection();
        error.setCode(ErrorCodes.Base.PRIMARY);
        error.setTitle(getTitle(session));
        error.setDescription(getDescription(session));
        return error;
    }
}
