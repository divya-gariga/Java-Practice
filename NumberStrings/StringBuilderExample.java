package NumberStrings;
public class StringBuilderExample {
    public static void main(String[] args) {

        // Create a StringBuilder
        StringBuilder sb = new StringBuilder("Hello");

        // 1. append
        sb.append(" World");
        System.out.println("append: " + sb);

        // 2. insert
        sb.insert(5, ",");
        System.out.println("insert: " + sb);

        // 3. replace
        sb.replace(0, 5, "Hi");
        System.out.println("replace: " + sb);

        // 4. delete
        sb.delete(2, 4);
        System.out.println("delete: " + sb);

        // 5. deleteCharAt
        sb.deleteCharAt(2);
        System.out.println("deleteCharAt: " + sb);

        // 6. reverse
        sb.reverse();
        System.out.println("reverse: " + sb);

        // Reverse back for next operations
        sb.reverse();

        // 7. capacity
        System.out.println("capacity: " + sb.capacity());

        // 8. length
        System.out.println("length: " + sb.length());

        // 9. charAt
        System.out.println("charAt(1): " + sb.charAt(1));

        // 10. setCharAt
        sb.setCharAt(1, '!');
        System.out.println("setCharAt: " + sb);

        // 11. substring
        String sub = sb.substring(0, 2);
        System.out.println("substring: " + sub);

        // 12. ensureCapacity
        sb.ensureCapacity(100);
        System.out.println("capacity after ensureCapacity: " + sb.capacity());

        // 13. trimToSize
        sb.trimToSize();
        System.out.println("capacity after trimToSize: " + sb.capacity());
    }
}
