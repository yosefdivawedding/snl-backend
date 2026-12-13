package com.snl.ecommerce.entity;

import com.snl.ecommerce.constant.DefaultValues;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorCollection {
    private String id = DefaultValues.EMPTY_STRING;
    private String code = DefaultValues.EMPTY_STRING;
    private String title = DefaultValues.EMPTY_STRING;
    private String description = DefaultValues.EMPTY_STRING;
    private String language = DefaultValues.EMPTY_STRING;
    private Boolean status = Boolean.FALSE;
    private Boolean isFormat = Boolean.FALSE;
    private Boolean isMapping = Boolean.FALSE;
}
