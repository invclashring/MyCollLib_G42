package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class WriteOnlyList<T> extends AbstractList<T> {

    private final List<T> delegate;

    public WriteOnlyList(List<T> list) {
        this.delegate = new ArrayList<>(list);
    }

    @Override
    public int size() {
        return delegate.size();
    }

    @Override
    public T get(int index) {
        throw new UnsupportedOperationException("WriteOnlyList: чтение запрещено");
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            @Override
            public boolean hasNext() {
                throw new UnsupportedOperationException("WriteOnlyList: чтение запрещено");
            }

            @Override
            public T next() {
                throw new UnsupportedOperationException("WriteOnlyList: чтение запрещено");
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException("WriteOnlyList: удаление через итератор запрещено");
            }
        };
    }

    @Override
    public void add(int index, T element) {
        delegate.add(index, element);
    }

    @Override
    public T set(int index, T element) {
        return delegate.set(index, element);
    }

    @Override
    public T remove(int index) {
        return delegate.remove(index);
    }
}