package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

public class WriteOnlyStack<T> extends ArrayDeque<T> {

    private final Deque<T> delegate;

    public WriteOnlyStack(Deque<T> stack) {
        this.delegate = new ArrayDeque<>(stack);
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
                throw new UnsupportedOperationException("WriteOnlyStack: чтение запрещено");
            }

            @Override
            public T next() {
                throw new UnsupportedOperationException("WriteOnlyStack: чтение запрещено");
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException("WriteOnlyStack: удаление через итератор запрещено");
            }
        };
    }

    @Override
    public T peek() {
        throw new UnsupportedOperationException("WriteOnlyStack: чтение запрещено");
    }

    @Override
    public void push(T element) {
        delegate.push(element);
    }

    @Override
    public T pop() {
        return delegate.pop();
    }
}