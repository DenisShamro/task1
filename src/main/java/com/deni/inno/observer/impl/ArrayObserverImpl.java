package com.deni.inno.observer.impl;

import com.deni.inno.entity.ArrayStat;
import com.deni.inno.entity.ArrayWarehouse;
import com.deni.inno.entity.IntArray;
import com.deni.inno.observer.ArrayObserver;
import com.deni.inno.service.ArrayCalculator;
import com.deni.inno.service.impl.IntArrayCalculatorImpl;

public class ArrayObserverImpl implements ArrayObserver {

    private static final ArrayCalculator<Integer, IntArray> calculator = new IntArrayCalculatorImpl();
    private static final int DEFAULT_VALUE = 0;

    @Override
    public void update(IntArray array) {
        if (array == null || array.length() == 0) {
            return;
        }

        ArrayStat stat = new ArrayStat(
                calculator.findMin(array).orElse(DEFAULT_VALUE),
                calculator.findMax(array).orElse(DEFAULT_VALUE),
                calculator.findSum(array).orElse(DEFAULT_VALUE),
                calculator.findAverage(array).orElse(0.0));
        ArrayWarehouse.getInstance().put(array.getId(), stat);
    }
}
