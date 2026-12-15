package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class CollectionUtils {

    public static <T> List<T> emptyList() {
        List<T> list = new ArrayList<>();
        return list;
    }

    public static <T> List<T> singletonList(T element) {
        List<T> list = new ArrayList<>();
        list.add(element);
        return list;
    }

    public static <T> List<T> readOnlyList(List<T> source) {
        List<T> copy = new ArrayList<>(source);
        return new ReadOnlyList<>(copy);
    }

    public static <T> List<T> writeOnlyList(List<T> source) {
        List<T> copy = new ArrayList<>(source);
        return new WriteOnlyList<>(copy);
    }

    public static <T> Set<T> readOnlySet(Set<T> source) {
        Set<T> copy = new HashSet<>(source);
        return new ReadOnlySet<>(copy);
    }

    public static <T> Set<T> writeOnlySet(Set<T> source) {
        Set<T> copy = new HashSet<>(source);
        return new WriteOnlySet<>(copy);
    }

    public static <K, V> Map<K, V> readOnlyMap(Map<K, V> source) {
        Map<K, V> copy = new HashMap<>(source);
        return new ReadOnlyMap<>(copy);
    }

    public static <K, V> Map<K, V> writeOnlyMap(Map<K, V> source) {
        Map<K, V> copy = new HashMap<>(source);
        return new WriteOnlyMap<>(copy);
    }

    public static <T> Queue<T> readOnlyQueue(Queue<T> source) {
        Queue<T> copy = new LinkedList<>(source);
        return new ReadOnlyQueue<>(copy);
    }

    public static <T> Queue<T> writeOnlyQueue(Queue<T> source) {
        Queue<T> copy = new LinkedList<>(source);
        return new WriteOnlyQueue<>(copy);
    }

    public static <T> Deque<T> readOnlyStack(Deque<T> source) {
        Deque<T> copy = new ArrayDeque<>(source);
        return new ReadOnlyStack<>(copy);
    }

    public static <T> Deque<T> writeOnlyStack(Deque<T> source) {
        Deque<T> copy = new ArrayDeque<>(source);
        return new WriteOnlyStack<>(copy);
    }
}