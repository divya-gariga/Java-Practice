package Collections.Set;

import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();

        // add elements
        set.add("A");
        set.add("B");
        set.add("C");
        set.add("A"); // duplicate ignored

        // remove by object
        set.remove("B");
//        set.remove(); doesnt allow

        // check membership
        System.out.println(set.contains("A")); // true

        // size
        System.out.println(set.size()); // 2

        // iterate
        for (String s : set) {
            System.out.println(s);
        }

        // clear
        set.clear();
        System.out.println(set.isEmpty()); // true
    }
}