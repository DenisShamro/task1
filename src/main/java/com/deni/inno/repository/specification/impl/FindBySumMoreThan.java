package com.deni.inno.repository.specification.impl;

import com.deni.inno.entity.ArrayStat;
import com.deni.inno.entity.ArrayWarehouse;
import com.deni.inno.entity.IntArray;
import com.deni.inno.repository.specification.ArraySpecification;

import java.util.Optional;

public class FindBySumMoreThan implements ArraySpecification {
    private final long sum;

    public FindBySumMoreThan(long sum) {
        this.sum = sum;
    }
    @Override
    public boolean specify(IntArray array) {
        Optional<ArrayStat> stat = ArrayWarehouse.getInstance().get(array.getId());
        return stat.isPresent() && stat.get().sum() > sum;
    }
}
