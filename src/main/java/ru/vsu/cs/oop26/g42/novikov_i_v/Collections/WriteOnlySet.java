package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.AbstractSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class WriteOnlySet<T> extends AbstractSet<T> {

    private final Set<T> delegate;

    public WriteOnlySet(Set<T> set) {
        this.delegate = new HashSet<>(set);
    }

    @Override
    public int size() {
        return delegate.size();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            @Override
            public boolean hasNext() {
                throw new UnsupportedOperationException("WriteOnlySet: чтение запрещено");
            }

            @Override
            public T next() {
                throw new UnsupportedOperationException("WriteOnlySet: чтение запрещено");
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException("WriteOnlySet: удаление через итератор запрещено");
            }
        };
    }

    @Override
    public boolean add(T element) {
        return delegate.add(element);
    }

    @Override
    public boolean remove(Object o) {
        return delegate.remove(o);
    }

    @Override
    public void clear() {
        delegate.clear();
    }
}