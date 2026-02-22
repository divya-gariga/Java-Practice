package Collections.List;
import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        // List methods
        list.add("A");
        list.add("B");
        list.add("C");

        list.addFirst("Start");
        list.addLast("End");

        System.out.println(list.getFirst()); // Start
        System.out.println(list.getLast());  // End

        list.removeFirst(); // removes Start
        list.removeLast();  // removes End
        System.out.println("get "+list.get(2));
        // Queue behavior
        list.offer("X");
        list.offer("Y");

        System.out.println(list.peek()); // X
        System.out.println(list.poll()); // removes X

        System.out.println(list);
    }

}
