package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.*;

public class CollectionUtils {

    public static <T> List<T> emptyList() {
        return new ArrayList<>();
    }

    public static <T> List<T> singletonList(T element) {
        List<T> list = new ArrayList<>();
        list.add(element);
        return list;
    }

    public static <T> List<T> readOnlyList(List<T> source) {
        List<T> copy = new ArrayList<>();
        for (T item : source) {
            copy.add(item);
        }
        return new ReadOnlyList<>(copy);
    }

    public static <T> List<T> writeOnlyList(List<T> source) {
        List<T> copy = new ArrayList<>();
        for (T item : source) {
            copy.add(item);
        }
        return new WriteOnlyList<>(copy);
    }

    public static <T> Set<T> emptySet() {
        return new HashSet<>();
    }

    public static <T> Set<T> singletonSet(T element) {
        Set<T> set = new HashSet<>();
        set.add(element);
        return set;
    }

    public static <T> Set<T> readOnlySet(Set<T> source) {
        Set<T> copy = new HashSet<>();
        for (T item : source) {
            copy.add(item);
        }
        return new ReadOnlySet<>(copy);
    }

    public static <T> Set<T> writeOnlySet(Set<T> source) {
        Set<T> copy = new HashSet<>();
        for (T item : source) {
            copy.add(item);
        }
        return new WriteOnlySet<>(copy);
    }

    public static <K, V> Map<K, V> emptyMap() {
        return new HashMap<>();
    }

    public static <K, V> Map<K, V> singletonMap(K key, V value) {
        Map<K, V> map = new HashMap<>();
        map.put(key, value);
        return map;
    }

    public static <K, V> Map<K, V> readOnlyMap(Map<K, V> source) {
        Map<K, V> copy = new HashMap<>();
        for (Map.Entry<K, V> entry : source.entrySet()) {
            copy.put(entry.getKey(), entry.getValue());
        }
        return new ReadOnlyMap<>(copy);
    }

    public static <K, V> Map<K, V> writeOnlyMap(Map<K, V> source) {
        Map<K, V> copy = new HashMap<>();
        for (Map.Entry<K, V> entry : source.entrySet()) {
            copy.put(entry.getKey(), entry.getValue());
        }
        return new WriteOnlyMap<>(copy);
    }

    public static <T> Queue<T> emptyQueue() {
        return new LinkedList<>();
    }

    public static <T> Queue<T> singletonQueue(T element) {
        Queue<T> queue = new LinkedList<>();
        queue.offer(element);
        return queue;
    }

    public static <T> Queue<T> readOnlyQueue(Queue<T> source) {
        Queue<T> copy = new LinkedList<>();
        for (T item : source) {
            copy.offer(item);
        }
        return new ReadOnlyQueue<>(copy);
    }

    public static <T> Queue<T> writeOnlyQueue(Queue<T> source) {
        Queue<T> copy = new LinkedList<>();
        for (T item : source) {
            copy.offer(item);
        }
        return new WriteOnlyQueue<>(copy);
    }

    public static <T> Deque<T> emptyStack() {
        return new ArrayDeque<>();
    }

    public static <T> Deque<T> singletonStack(T element) {
        Deque<T> stack = new ArrayDeque<>();
        stack.push(element);
        return stack;
    }

    public static <T> Deque<T> readOnlyStack(Deque<T> source) {
        Deque<T> copy = new ArrayDeque<>();
        for (T item : source) {
            copy.push(item);
        }
        return new ReadOnlyStack<>(copy);
    }

    public static <T> Deque<T> writeOnlyStack(Deque<T> source) {
        Deque<T> copy = new ArrayDeque<>();
        for (T item : source) {
            copy.push(item);
        }
        return new WriteOnlyStack<>(copy);
    }
}