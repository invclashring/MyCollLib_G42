package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.Collections;
import java.util.List;

public class CollectionUtils {
    public static <T> List <T> emptyList(){
        return Collections.emptyList();
    }

    public static <T> List<T> singletonList(T element) {
        return Collections.singletonList(element);
    }

    public static <T> List<T> readOnlyList(List<T> list){
        return new ReadOnlyList<>(list);
    }

    public static <T> List<T> writeOnlyList(List<T> list){
        return new WriteOnlyList<>(list);
    }
}
