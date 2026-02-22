package Constructor;

class ParentConstructorPractice {
    ParentConstructorPractice(){

    }
}
class ChildConstructorPractice extends ParentConstructorPractice{
    void sum(int... numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        System.out.println("Sum = " + total);
    }}

public class ConstructorPractice {
    public static void main(String[] args) {
        System.out.println("HI");
        ChildConstructorPractice obj=new ChildConstructorPractice();
        obj.sum(1,2,3);
    }
}