package Collections.Set;

import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<Integer> ts = new TreeSet<>();

        // add elements (automatically sorted)
        ts.add(20);
        ts.add(5);
        ts.add(15);
        ts.add(10);

        System.out.println(ts); // [5, 10, 15, 20]
        // navigation methods
        System.out.println(ts.first());      // 5
        System.out.println(ts.last());       // 20

        System.out.println(ts.lower(15));    // 10
        System.out.println(ts.higher(15));   // 20

        System.out.println(ts.floor(15));    // 15
        System.out.println(ts.ceiling(16));  // 20

        // poll methods (remove + return)
        System.out.println(ts.pollFirst());  // 5
        System.out.println(ts.pollLast());   // 20

        System.out.println(ts); // [10, 15]

        // descending view
        System.out.println(ts.descendingSet()); // [15, 10]
    }
}