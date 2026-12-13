package com.snl.ecommerce.model.utility;

import java.text.SimpleDateFormat;
import java.util.Date;
import org.springframework.context.i18n.LocaleContextHolder;
import com.snl.ecommerce.constant.DateFormats;

public class DateConversion {
    public static String toISO8601() {
        var locale = LocaleContextHolder.getLocale();
        var dateFormat = new SimpleDateFormat(DateFormats.ISO_8601, locale);
        return dateFormat.format(new Date());
    }
}
