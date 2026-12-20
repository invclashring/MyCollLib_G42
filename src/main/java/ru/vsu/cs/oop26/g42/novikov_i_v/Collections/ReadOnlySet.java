package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.AbstractSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

public class ReadOnlySet<T> extends AbstractSet<T> {

    private final Set<T> delegate;

    public ReadOnlySet(Set<T> set) {
        this.delegate = new HashSet<>(set);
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
                throw new UnsupportedOperationException("ReadOnlySet: удаление через итератор запрещено");
            }
        };
    }

    @Override
    public boolean add(T element) {
        throw new UnsupportedOperationException("ReadOnlySet: добавление запрещено");
    }

    @Override
    public boolean remove(Object o) {
        throw new UnsupportedOperationException("ReadOnlySet: удаление запрещено");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("ReadOnlySet: очистка запрещена");
    }
}