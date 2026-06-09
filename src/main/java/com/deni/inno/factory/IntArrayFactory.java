package com.deni.inno.factory;

import com.deni.inno.entity.IntArray;

public class IntArrayFactory {

    public IntArray createIntArray(long id, int[] array) {
        return new IntArray(id, array);
    }
}
