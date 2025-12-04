public class Lab10Fredericks0300722 {
    public static void main(String[] args) {
            String[] attendees1 = {"Greg", "Frank", "Loyola"};
            Fun fun1 = new Fun("Heck yeah!", "Let's go!", attendees1);
            String[] attendees2 = {"Ella", "Alexa"};
            Fun fun2 = new Fun("Booya Booya", "Yep yep yep", attendees2);
            System.out.println(fun1);
            System.out.println(fun2);
            fun1.exclaim(4);
            fun2.exclaim(2);
            System.out.println("We have " + Fun.getEventsCreated() + " parties happening");
    }
}
