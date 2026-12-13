package com.snl.ecommerce.model.base;

import com.snl.ecommerce.constant.DefaultValues;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Session {
    private String uuid = DefaultValues.EMPTY_STRING;
    private String language = DefaultValues.EMPTY_STRING;
}
