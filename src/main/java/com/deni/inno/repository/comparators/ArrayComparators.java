package com.deni.inno.repository.comparators;

import com.deni.inno.entity.IntArray;

import java.util.Comparator;

public class ArrayComparators {

    private ArrayComparators() {
    }

    public static final Comparator<IntArray> BY_ID = Comparator.comparingLong(IntArray::getId);
    public static final Comparator<IntArray> BY_COUNT_OF_ELEMENTS = Comparator.comparing(IntArray::length);
    public static final Comparator<IntArray> BY_FIRST_ELEMENT =
            Comparator.comparingInt(array -> array.getArray()[0]);
}
