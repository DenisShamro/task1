package com.deni.inno.service;

import com.deni.inno.entity.AbstractArrayWrapper;

import java.util.Optional;

public interface ArrayCalculator<T extends Number, W extends AbstractArrayWrapper> {

    Optional<T> findMin(W array);
    Optional<T> findMax(W array);
    Optional<T> findSum(W array);
    Optional<Double> findAverage(W array);
}
