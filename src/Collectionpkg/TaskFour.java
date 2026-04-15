package Collectionpkg;

import java.util.HashSet;
import java.util.Arrays;

public class TaskFour {
    public static void main(String[] args) {
        HashSet<Integer> set1 = new HashSet<>();
        set1.add(1);
        set1.add(2);
        set1.add(3);
        set1.add(4);
        set1.add(5);
        HashSet<Integer> set2 = new HashSet<>();
        set2.add(4);
        set2.add(5);
        set2.add(6);
        set2.add(7);
        set2.add(8);
        HashSet<Integer> common = new HashSet<>(set1);
        common.retainAll(set2);
        System.out.println("Common elements: " + common); 
        HashSet<Integer> unique = new HashSet<>(set1);
        unique.removeAll(set2);
        System.out.println("Unique to Set 1: " + unique); 
        }
}
