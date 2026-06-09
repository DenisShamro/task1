package com.deni.inno.entity;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ArrayWarehouse {
    private static final ArrayWarehouse instance = new ArrayWarehouse();
    private final Map<Long, ArrayStat> arrayStatMap = new HashMap<>();

    private ArrayWarehouse() {
    }

    public static ArrayWarehouse getInstance() {
        return instance;
    }

    public void put(long id, ArrayStat statistics) {
        if (statistics != null) {
            arrayStatMap.put(id, statistics);
        }
    }

    public Optional<ArrayStat> get(long id) {
        return Optional.ofNullable(arrayStatMap.get(id));
    }

    public void remove(long id) {
        arrayStatMap.remove(id);
    }
}
