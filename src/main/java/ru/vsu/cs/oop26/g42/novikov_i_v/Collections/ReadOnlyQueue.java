package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class ReadOnlyQueue<T> extends AbstractQueue<T> {

    private final Queue<T> delegate;

    public ReadOnlyQueue(Queue<T> queue) {
        this.delegate = new LinkedList<>(queue);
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
    public T peek() {
        return delegate.peek();
    }

    @Override
    public boolean offer(T element) {
        throw new UnsupportedOperationException("ReadOnlyQueue: добавление запрещено");
    }

    @Override
    public T poll() {
        throw new UnsupportedOperationException("ReadOnlyQueue: извлечение запрещено");
    }
}