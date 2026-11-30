package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.ArrayList;
import java.util.AbstractList;
import java.util.List;

public class ReadOnlyList<T> extends AbstractList<T> {
    private final List<T> delegate;

    public ReadOnlyList(List<T> list){
        this.delegate = new ArrayList<>(list);
    }

    @Override
    public T get(int index) {
        return delegate.get(index);
    }

    @Override
    public int size() {
        return delegate.size();
    }

    @Override
    public T set(int index, T element) {
        throw new UnsupportedOperationException("ReadOnlyList: изменение запрещено");
    }

    @Override
    public void add(int index, T element) {
        throw new UnsupportedOperationException("ReadOnlyList: добавление запрещено");
    }

    @Override
    public T remove(int index) {
        throw new UnsupportedOperationException("ReadOnlyList: удаление запрещено");
    }
}
