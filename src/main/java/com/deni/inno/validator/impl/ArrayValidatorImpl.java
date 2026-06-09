package com.deni.inno.validator.impl;

import com.deni.inno.validator.ArrayValidator;

public class ArrayValidatorImpl implements ArrayValidator {

    private static final String REGEXP_WHITE_LIST = "^(\\s*-?\\d+\\s*[,-]?)*\\s*$";

    @Override
    public boolean isValid(String line) {
        if (line == null) return false;
        return line.matches(REGEXP_WHITE_LIST);
    }
}
