package NestedClasses;//public class NestedClasses.OuterClass {
//
//    String outerField = "Outer field";
//    static String staticOuterField = "Static outer field";
//
//    class InnerClass {
//        static int a=10;
//        void accessMembers() {
//            System.out.println(outerField);
//            System.out.println(staticOuterField);
//            System.out.println(a);
//        }
//    }
//
//    static class StaticNestedClass {
//        void accessMembers(NestedClasses.OuterClass outer) {
//            // Compiler error: Cannot make a static reference to the non-static
//            //     field outerField
//            // System.out.println(outerField);
//            System.out.println(outer.outerField);
//            System.out.println(staticOuterField);
//        }
//    }
//
//    public static void main(String[] args) {
//        System.out.println("Inner class:");
//        System.out.println("------------");
//        NestedClasses.OuterClass outerObject = new NestedClasses.OuterClass();
//        NestedClasses.OuterClass.InnerClass innerObject = outerObject.new InnerClass();
//        innerObject.accessMembers();
//        System.out.println(InnerClass.a);
//
//        System.out.println("\nStatic nested class:");
//        System.out.println("--------------------");
//        StaticNestedClass staticNestedObject = new StaticNestedClass();
//        staticNestedObject.accessMembers(outerObject);
//
//        System.out.println("\nTop-level class:");
//        System.out.println("--------------------");
//        TopLevelClass.java topLevelObject = new TopLevelClass.java();
//        topLevelObject.accessMembers(outerObject);
//    }
//}

public class OuterClass{
    int x;
    final int a=10;
    protected class Inner{
        void print(){
            System.out.println(x);
        }
    }
    void test(){
        Inner i= new Inner();
        i.print();
    }


}
class SomeClass extends OuterClass{
    public static void main(String[] args) {
        OuterClass out=new OuterClass();
        out.test();
        OuterClass.Inner in=out.new Inner();
        in.print();

    }
}