package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class ReadOnlyList<T> extends AbstractList<T> {

    private final List<T> delegate;

    public ReadOnlyList(List<T> list) {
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
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private final Iterator<T> innerIterator = delegate.iterator();

            @Override
            public boolean hasNext() {
                return innerIterator.hasNext();
            }

            @Override
            public T next() {
                if (!innerIterator.hasNext()) {
                    throw new NoSuchElementException();
                }
                return innerIterator.next();
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException("ReadOnlyList: удаление через итератор запрещено");
            }
        };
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