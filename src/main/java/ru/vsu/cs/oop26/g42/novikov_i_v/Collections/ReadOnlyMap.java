package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public class ReadOnlyMap<K, V> extends AbstractMap<K, V> {

    private final Map<K, V> delegate;

    public ReadOnlyMap(Map<K, V> map) {
        this.delegate = new HashMap<>(map);
    }

    @Override
    public Set<Entry<K, V>> entrySet() {
        return new AbstractSet<Entry<K, V>>() {
            @Override
            public Iterator<Entry<K, V>> iterator() {
                return new Iterator<Entry<K, V>>() {
                    private final Iterator<Entry<K, V>> innerIterator = delegate.entrySet().iterator();

                    @Override
                    public boolean hasNext() {
                        return innerIterator.hasNext();
                    }

                    @Override
                    public Entry<K, V> next() {
                        if (!innerIterator.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        return innerIterator.next();
                    }

                    @Override
                    public void remove() {
                        throw new UnsupportedOperationException("ReadOnlyMap: удаление через итератор запрещено");
                    }
                };
            }

            @Override
            public int size() {
                return delegate.size();
            }
        };
    }

    @Override
    public V get(Object key) {
        return delegate.get(key);
    }

    @Override
    public int size() {
        return delegate.size();
    }

    @Override
    public V put(K key, V value) {
        throw new UnsupportedOperationException("ReadOnlyMap: добавление запрещено");
    }

    @Override
    public V remove(Object key) {
        throw new UnsupportedOperationException("ReadOnlyMap: удаление запрещено");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("ReadOnlyMap: очистка запрещена");
    }
}