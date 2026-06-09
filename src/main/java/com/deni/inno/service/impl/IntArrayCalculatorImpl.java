package com.deni.inno.service.impl;

import com.deni.inno.entity.IntArray;
import com.deni.inno.service.ArrayCalculator;

import java.util.Optional;

public class IntArrayCalculatorImpl implements ArrayCalculator<Integer, IntArray> {

    @Override
    public Optional<Integer> findMin(IntArray intArray) {
        if (intArray == null || intArray.length() == 0) {
            return Optional.empty();
        }
        int[] array = intArray.getArray();
        int result = array[0];
        for (int i = 1; i < array.length; i++) {
            result = Math.min(result, array[i]);
        }
        return Optional.of(result);
    }

    @Override
    public Optional<Integer> findMax(IntArray intArray) {
        if (intArray == null || intArray.length() == 0) {
            return Optional.empty();
        }
        int[] array = intArray.getArray();
        int result = array[0];
        for (int i = 1; i < array.length; i++) {
            result = Math.max(result, array[i]);
        }
        return Optional.of(result);
    }

    @Override
    public Optional<Integer> findSum(IntArray intArray) {
        if (intArray == null || intArray.length() == 0) {
            return Optional.empty();
        }
        int[] array = intArray.getArray();
        int result = array[0];
        for (int i = 1; i < array.length; i++) {
            result += array[i];
        }
        return Optional.of(result);
    }

    @Override
    public Optional<Double> findAverage(IntArray intArray) {
        if (intArray == null || intArray.length() == 0) {
            return Optional.empty();
        }
        int[] array = intArray.getArray();
        double result = array[0];
        for (int i = 1; i < array.length; i++) {
            result += array[i];
        }
        return Optional.of(result / array.length);
    }
}
