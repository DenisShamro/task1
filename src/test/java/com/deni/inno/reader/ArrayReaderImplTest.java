package com.deni.inno.reader;

import com.deni.inno.entity.IntArray;
import com.deni.inno.exception.ArrayException;
import com.deni.inno.reader.impl.ArrayReaderImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ArrayReaderImplTest {
    private final ArrayReader reader = new ArrayReaderImpl();

    @Test
    void readDataFromFile_ShouldReturnExpectedResult() throws ArrayException {
        String path = "array_file.txt";
        List<String> expectedOutput = List.of("1, 2, 3", "1 - 2 - 3", "", "3 4 7", "", "1y1 21 32", "10, 20, abc"
                , "-5, -10, 15");

        List<String> result = reader.readDataFromFile(path);

        Assertions.assertEquals(expectedOutput, result);
    }

    @Test
    void readDataFromFile_ShouldTrowArrayException() throws ArrayException {
        String path = "void.txt";

        Assertions.assertThrows(ArrayException.class, () -> reader.readDataFromFile(path), "File is not found");
    }
}