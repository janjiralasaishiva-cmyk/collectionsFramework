@FunctionalInterface
public interface InterfaceExample {
    void show();
    static void display(){
        System.out.println("Display method");
    }
    default void screen(){
        System.out.println("Screen method");
    }
}
