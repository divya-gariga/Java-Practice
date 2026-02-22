package NumberStrings;

public class NumberClass {

public void practice() {
    //Numbers
    //convert this obj to primitive
    Integer i =10;
    int j=i.intValue();
    //some methods
    //convert string to int
    int nine=Integer.parseInt("9");
    System.out.println("a "+nine);
    //to int to string
    System.out.println(Integer.toString(9));
    System.out.println(i.toString(9));

    // valueOf() that converts a string to an object of that type
//    float a = (Float.valueOf(args[0])).floatValue();
// Number   also provides a parseXXXX() method. For example, parseFloat() can be used to convert strings to primitive numbers

    double a = -191.635;
    double b = 43.74;
    int c = 16, d = 45;

    System.out.printf("The absolute value " + "of %.3f is %.3f%n",
            a, Math.abs(a));

    System.out.printf("The ceiling of " + "%.2f is %.0f%n",
            b, Math.ceil(b));

    System.out.printf("The floor of " + "%.2f is %.0f%n",
            b, Math.floor(b));

    System.out.printf("The rint of %.2f " + "is %.0f%n",
            b, Math.rint(b));

    System.out.printf("The max of %d and " + "%d is %d%n",
            c, d, Math.max(c, d));

    System.out.printf("The min of of %d " + "and %d is %d%n",
            c, d, Math.min(c, d));
    System.out.format("The value of the float variable is " +
            "%f, while the value of the " + "integer variable is %d, " +
            "and the string is %s", 10.0, 11, "12");
    double x = 11.635;
    double y = 2.76;
    int number = (int)(Math.random() * 10);

    System.out.printf("pow(%.3f, %.3f) " + "is %.3f%n",
            x, y, Math.pow(x, y));
    String s1 = new String("hello");
    String s2 = new String("hello");
    System.out.println(s1 == s2);       // false (different objects)
    System.out.println(s1.equals(s2));   // true (String overrides equals)
}

    public static void main(String[] args) {
        NumberClass nc=new NumberClass();
        nc.practice();
    }

}
