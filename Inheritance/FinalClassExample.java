package Inheritance;

//final
 class A {
    final void show() {
        System.out.println("A show");
    }
}

public class FinalClassExample extends A {
    void test() {
        show();        // allowed
        super.show();  // allowed
    }

    public static void main(String[] args) {
        FinalClassExample b=new FinalClassExample();
        b.test();
    }
}