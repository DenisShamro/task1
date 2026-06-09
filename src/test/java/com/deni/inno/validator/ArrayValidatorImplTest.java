package com.deni.inno.validator;

import com.deni.inno.validator.impl.ArrayValidatorImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayValidatorImplTest {
    private final ArrayValidator validator = new ArrayValidatorImpl();

    @Test
    void isValid_ShouldValidateVariousStrings() {
        assertAll(
                "Проверка валидных и невалидных строк",
                () -> assertTrue(validator.isValid("1, 2, 3")),
                () -> assertTrue(validator.isValid("1 - 2 - 3")),
                () -> assertTrue(validator.isValid("   ")),
                () -> assertTrue(validator.isValid("11- 2 -")),

                () -> assertFalse(validator.isValid("1y1 21")),
                () -> assertFalse(validator.isValid("6..5"))
                );
    }
}
