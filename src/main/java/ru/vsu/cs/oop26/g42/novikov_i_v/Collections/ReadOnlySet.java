package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.AbstractSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class ReadOnlySet<T> extends AbstractSet<T> {
    private final Set<T> delegate;

    public ReadOnlySet(Set<T> set) {
        this.delegate = new HashSet<>(set);
    }

    @Override
    public Iterator<T> iterator() {
        return delegate.iterator();
    }

    @Override
    public int size() {
        return delegate.size();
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
