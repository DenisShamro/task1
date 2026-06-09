package com.deni.inno.repository.specification.impl;

import com.deni.inno.entity.IntArray;
import com.deni.inno.repository.specification.ArraySpecification;

public class FindByIdSpecification implements ArraySpecification {
    private final long targetId;

    public FindByIdSpecification(long targetId) {
        this.targetId = targetId;
    }
    @Override
    public boolean specify(IntArray array) {
        return array.getId() == targetId;
    }
}
