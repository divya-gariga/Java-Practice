package Collections.Map;

import java.util.TreeMap;
import java.util.Map;

public class TreeMapDemo {
    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();

        map.put(10, "A");
        map.put(5, "B");
        map.put(20, "C");
        map.put(15, "D");

        System.out.println("Sorted order: " + map);

        // get
        System.out.println("map.get(15): " + map.get(15));

        // remove
        map.remove(10);
        System.out.println("After remove(10): " + map);

        // entrySet iteration
        System.out.println("\nIterating using entrySet:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
