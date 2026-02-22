package Collections.Map;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        // put entries
        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");

        System.out.println("Initial Map: " + map);

        // get
        System.out.println("map.get(20): " + map.get(20));

        // remove by key
        map.remove(30);
        System.out.println("After remove(30): " + map);

        // keySet view
        System.out.println("Keys: " + map.keySet());

        // values view
        System.out.println("Values: " + map.values());

        // entrySet view
        System.out.println("Entry Set: " + map.entrySet());

        // iterate using entrySet
        System.out.println("\nIterating using entrySet:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        // iterate using keySet
        System.out.println("\nIterating using keySet:");
        for (Integer key : map.keySet()) {
            System.out.println("Key: " + key + ", Value: " + map.get(key));
        }

        // iterate using values
        System.out.println("\nIterating using values:");
        for (String value : map.values()) {
            System.out.println("Value: " + value);
        }
        System.out.printf(String.valueOf(map));
    }
}