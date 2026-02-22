package NestedClasses;

public class AnonymousClass {
    public void sayHello(){}
    interface HelloWorld {
        public void greet();
        public void greetSomeone(String someone);
    }

    HelloWorld hw=new HelloWorld() {
        @Override
        public void greet() {

        }

        @Override
        public void greetSomeone(String someone) {

        }
    };

    public enum DayOfWeek{
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    public void enumCheck(){
        DayOfWeek weekStart = DayOfWeek.MONDAY;
        if (weekStart == DayOfWeek.MONDAY) {
            System.out.println("The week starts on Monday.");
        }
        DayOfWeek someDay = DayOfWeek.FRIDAY;

        switch (someDay) {
            case MONDAY ->
                    System.out.println("The week just started.");
            case TUESDAY, WEDNESDAY, THURSDAY ->
                    System.out.println("We are somewhere in the middle of the week.");
            case FRIDAY ->
                    System.out.println("The weekend is near.");
            case SATURDAY, SUNDAY ->
                    System.out.println("Weekend");
            default ->
                    throw new AssertionError("Should not happen");
        }

    }

    public static void main(String[] args) {
        AnonymousClass ac=new AnonymousClass();
        ac.enumCheck();
    }
}
