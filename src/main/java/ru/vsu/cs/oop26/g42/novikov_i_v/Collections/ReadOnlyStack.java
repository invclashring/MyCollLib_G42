package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ReadOnlyStack<T> extends ArrayDeque<T> {

    private final Deque<T> delegate;

    public ReadOnlyStack(Deque<T> stack) {
        this.delegate = new ArrayDeque<>(stack);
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
                throw new UnsupportedOperationException("ReadOnlyStack: удаление через итератор запрещено");
            }
        };
    }

    @Override
    public T peek() {
        return delegate.peek();
    }

    @Override
    public void push(T element) {
        throw new UnsupportedOperationException("ReadOnlyStack: добавление запрещено");
    }

    @Override
    public T pop() {
        throw new UnsupportedOperationException("ReadOnlyStack: извлечение запрещено");
    }
}