package Collections.List;

import java.lang.String;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        // add
        list.add("A");
        list.add("B");
        list.add("C");

        // add at index
        list.add(1, "X"); // A, X, B, C

        // get
        System.out.println(list.get(2)); // B

        // set
        list.set(2, "Y"); // A, X, Y, C

        // remove by index
        list.remove(1); // removes X

        // remove by object
        list.remove("C");
        //list.remove(Integer.valueOf(1)) fr numbers;

        // contains
        System.out.println(list.contains("A")); // true

        // size
        System.out.println(list.size()); // 2

        Collections.sort(list);
        Collections.binarySearch(list,"A");
        Collections.sort(list,Collections.reverseOrder());
        System.out.println(list);
    }
}
