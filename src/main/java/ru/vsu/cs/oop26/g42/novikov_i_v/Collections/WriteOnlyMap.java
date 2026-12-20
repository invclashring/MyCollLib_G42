package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class WriteOnlyMap<K, V> extends AbstractMap<K, V> {

    private final Map<K, V> delegate;

    public WriteOnlyMap(Map<K, V> map) {
        this.delegate = new HashMap<>(map);
    }

    @Override
    public Set<Entry<K, V>> entrySet() {
        return new AbstractSet<Entry<K, V>>() {
            @Override
            public Iterator<Entry<K, V>> iterator() {
                return new Iterator<Entry<K, V>>() {
                    @Override
                    public boolean hasNext() {
                        throw new UnsupportedOperationException("WriteOnlyMap: чтение запрещено");
                    }

                    @Override
                    public Entry<K, V> next() {
                        throw new UnsupportedOperationException("WriteOnlyMap: чтение запрещено");
                    }

                    @Override
                    public void remove() {
                        throw new UnsupportedOperationException("WriteOnlyMap: удаление запрещено");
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
        throw new UnsupportedOperationException("WriteOnlyMap: чтение запрещено");
    }

    @Override
    public int size() {
        return delegate.size();
    }

    @Override
    public V put(K key, V value) {
        return delegate.put(key, value);
    }

    @Override
    public V remove(Object key) {
        return delegate.remove(key);
    }

    @Override
    public void clear() {
        delegate.clear();
    }
}