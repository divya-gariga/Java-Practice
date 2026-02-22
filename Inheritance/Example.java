//interface methods
package Inheritance;
 interface Animal {
    default public String identifyMyself() {
        return "I am an animal.";
    }
}

 interface EggLayer extends Animal {
    default public String identifyMyself() {
        return "I am able to lay eggs.";
    }
}

 interface FireBreather extends Animal { }

public class Example implements EggLayer, FireBreather {
    public static void main (String... args) {
        Example myApp = new Example();
        System.out.println(myApp.identifyMyself());
    }
}
