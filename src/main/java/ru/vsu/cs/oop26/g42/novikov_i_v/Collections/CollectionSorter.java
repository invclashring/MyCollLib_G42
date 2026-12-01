package ru.vsu.cs.oop26.g42.novikov_i_v.Collections;

import java.util.List;

public class CollectionSorter {

    public static <T extends Comparable<T>> void sort(List<T> list){
        for (int i = 0; i < list.size() - 1; i++){
            for (int j = 0; j < list.size() - 1 - i; j++){
                if (list.get(j).compareTo(list.get(j + 1)) > 0){
                    T temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }

    public static <T> int search(List<T> list, T element){
        for (int i = 0; i < list.size(); i++){
            if (java.util.Objects.equals(list.get(i), element)){
                return i;
            }
        }
        return -1;
    }

    public static <T> List<Integer> searchAll(List<T> list, T element){
        List<Integer> indexes = new java.util.ArrayList<>();

        for (int i = 0; i < list.size(); i++){
            if (java.util.Objects.equals(list.get(i), element)){
                indexes.add(i);
            }
        }
        return indexes;
    }
}
