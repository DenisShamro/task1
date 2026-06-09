package com.deni.inno.parser.impl;

import com.deni.inno.entity.IntArray;
import com.deni.inno.parser.ArrayParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.regex.Pattern;

public class ArrayParserImpl implements ArrayParser {

    private static final Pattern NUMBER_PATTERN = Pattern.compile("-?\\d+");
    private static final Logger logger = LogManager.getLogger(ArrayParserImpl.class);

    @Override
    public IntArray parse(String line) {
        if (line.isBlank()) {
            return new IntArray(1, new int[0]);
        }
        int[] parsedArray = NUMBER_PATTERN.matcher(line)
                .results()
                .mapToInt(match -> Integer.parseInt(match.group()))
                .toArray();

        return new IntArray(2, parsedArray);
    }
}
