package com.deni.inno.repository;

import com.deni.inno.entity.IntArray;
import com.deni.inno.repository.specification.ArraySpecification;

import java.util.Comparator;
import java.util.List;

public interface ArrayRepository {

    List<IntArray> query(ArraySpecification specification);

    void sort(Comparator<IntArray> comparator);
    //void add(IntArray array);

    //void addAll(List<IntArray> arrays);

    //Optional<IntArray> findById(long id);

}
