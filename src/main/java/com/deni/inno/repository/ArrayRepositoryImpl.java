package com.deni.inno.repository;

import com.deni.inno.entity.IntArray;
import com.deni.inno.repository.specification.ArraySpecification;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ArrayRepositoryImpl implements ArrayRepository {
    private static ArrayRepositoryImpl instance;
    private static List<IntArray> storage = new ArrayList<>();

    private ArrayRepositoryImpl() {
    }

    public static ArrayRepositoryImpl getInstance() {
        if (instance == null) {
            instance = new ArrayRepositoryImpl();
        }
        return instance;
    }

    @Override
    public List<IntArray> query(ArraySpecification specification) {
        return storage.stream().filter(specification::specify).toList();
    }

    @Override
    public void sort(Comparator<IntArray> comparator) {
        storage.sort(comparator);
    }
}
