package com.deni.inno.parser;

import com.deni.inno.entity.IntArray;
import com.deni.inno.parser.impl.ArrayParserImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayParserImplTest {

    private final ArrayParser parser = new ArrayParserImpl();

    @Test
    void parse_ShouldExtractNumbersCorrectly() {
        IntArray expectedSimple = new IntArray(new int[]{1, 2, 3});
        IntArray expectedWithNegatives = new IntArray(new int[]{11, -5, 42, -8});

        assertAll(
                () -> assertEquals(expectedSimple, parser.parse("1, 2, 3")),
                () -> assertEquals(expectedSimple, parser.parse("1 - 2 - 3")),
                () -> assertEquals(expectedWithNegatives, parser.parse(" 11, -5 – 42 - -8 "))
        );
    }
}