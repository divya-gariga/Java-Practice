package Collections.Map;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(10, "A");
        map.put(5, "B");
        map.put(20, "C");
        map.put(15, "D");

        System.out.println("Insertion order: " + map);

        // get
        System.out.println("map.get(20): " + map.get(20));

        // remove
        map.remove(5);
        System.out.println("After remove(5): " + map);

        // entrySet iteration
        System.out.println("\nIterating using entrySet:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}