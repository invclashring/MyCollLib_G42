package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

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
        return delegate.iterator();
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