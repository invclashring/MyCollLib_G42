package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

public class ReadOnlyQueue<T> extends AbstractQueue<T> {

    private final Queue<T> delegate;

    public ReadOnlyQueue(Queue<T> queue) {
        this.delegate = new LinkedList<>(queue);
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
                throw new UnsupportedOperationException("ReadOnlyQueue: удаление через итератор запрещено");
            }
        };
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