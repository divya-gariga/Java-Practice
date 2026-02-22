package Inheritance;

public class Bicycle {
    public static void testClassMethod() {
        System.out.println("The static method in Bicycle");
    }
    public void changeGear() {
        System.out.println("change gear");
    }
}

class MountainBike extends Bicycle{
    public static void testClassMethod() {
        System.out.println("The static method in Mountainbike");
    }
    public void newMethod(){
        System.out.println("new method");
    }
    public static void main(String[] args) {
        MountainBike obj = new MountainBike();
        Bicycle obj1 = new MountainBike();
        if(obj1 instanceof Bicycle){
            Bicycle ob2= (Bicycle) obj1;
            ob2.changeGear();
        }
        //hiding
        Bicycle bicycle=new MountainBike();
        bicycle.testClassMethod();
        System.out.println(obj1);

    }
}