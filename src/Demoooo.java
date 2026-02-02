public class Demoooo{
    public static void main(String args[]) {
        InterfaceExample ie = () -> {
            System.out.println("This is show method using lambda expression");
        };
        ie.show();
        ie.screen();
        InterfaceExample.display();
    }
}
