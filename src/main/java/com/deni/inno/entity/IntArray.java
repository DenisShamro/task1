package com.deni.inno.entity;

import com.deni.inno.observer.ArrayObservable;
import com.deni.inno.observer.ArrayObserver;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IntArray extends AbstractArrayWrapper implements ArrayObservable {
    private long id;
    private final int[] array;
    private final List<ArrayObserver> observers = new ArrayList<>();

    public IntArray(long id, int[] array) {
        this.id = id;
        this.array = Arrays.copyOf(array, array.length);
    }

    @Override
    public int length() {
        return array.length;
    }

    @Override
    public void attach(ArrayObserver observer) {
        observers.add(observer);
    }

    @Override
    public void detach(ArrayObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (ArrayObserver observer : observers) {
            observer.update(this);
        }
    }

    public void setElement(int index, int value) {
        if (index >= 0 && index < array.length) {
            this.array[index] = value;
            notifyObservers();
        }
    }

    public int[] getArray() {
        return Arrays.copyOf(array, array.length);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        IntArray intArray = (IntArray) o;
        return id == intArray.id && Arrays.equals(array, intArray.array);
    }

    @Override
    public int hashCode() {
        int hash = Arrays.hashCode(array);
        return (31 * hash + Long.hashCode(id));
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("IntArray{");
        sb.append("array=").append(Arrays.toString(array)).append('}');
        return sb.toString();
    }
}
