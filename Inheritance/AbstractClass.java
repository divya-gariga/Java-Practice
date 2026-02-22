package Inheritance;

abstract class AbstractSuperClass {
    abstract void print();
     void check(){
        System.out.println("check");
    }

}
public class AbstractClass extends AbstractSuperClass{

    @Override
    void print() {
        System.out.println("print");

    }

    public static void main(String[] args) {
        AbstractClass ab=new AbstractClass();
        ab.print();
        ab.check();
    }
}
