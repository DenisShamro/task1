package com.deni.inno.repository.specification.impl;

import com.deni.inno.entity.ArrayStat;
import com.deni.inno.entity.ArrayWarehouse;
import com.deni.inno.entity.IntArray;
import com.deni.inno.repository.specification.ArraySpecification;

import java.util.Optional;

public class FindByAverageLessThan implements ArraySpecification {
    private final long average;

    public FindByAverageLessThan(long average) {
        this.average = average;
    }
    @Override
    public boolean specify(IntArray array) {
        Optional<ArrayStat> stat = ArrayWarehouse.getInstance().get(array.getId());
        return stat.isPresent() && stat.get().average() > average;
    }
}
