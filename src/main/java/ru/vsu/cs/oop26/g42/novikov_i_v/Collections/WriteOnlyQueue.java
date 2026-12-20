package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class WriteOnlyQueue<T> extends AbstractQueue<T> {

    private final Queue<T> delegate;

    public WriteOnlyQueue(Queue<T> queue) {
        this.delegate = new LinkedList<>(queue);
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
                throw new UnsupportedOperationException("WriteOnlyQueue: чтение запрещено");
            }

            @Override
            public T next() {
                throw new UnsupportedOperationException("WriteOnlyQueue: чтение запрещено");
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException("WriteOnlyQueue: удаление через итератор запрещено");
            }
        };
    }

    @Override
    public T peek() {
        throw new UnsupportedOperationException("WriteOnlyQueue: чтение запрещено");
    }

    @Override
    public boolean offer(T element) {
        return delegate.offer(element);
    }

    @Override
    public T poll() {
        return delegate.poll();
    }
}