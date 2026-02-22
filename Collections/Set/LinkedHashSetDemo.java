package Collections.Set;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo {
    public static void main(String[] args) {
        LinkedHashSet<String> set = new LinkedHashSet<>();

        set.add("A");
        set.add("C");
        set.add("B");
        set.add("D");

        System.out.println("Insertion order: " + set);

        // remove an element
        set.remove("C");
        System.out.println("After removing C: " + set);

        // add another element
        set.add("E");
        System.out.println("After adding E: " + set);

        // iterate
        for (String s : set) {
            System.out.println("Iterating: " + s);
        }
    }
}