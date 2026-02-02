package Inner_Interfaces;

public interface InterfaceInInterface {
    default void show(){
        System.out.println("Show Method..");
    }
    default void display(){
        System.out.println("Display Method..");
    }
    default void outer(){
        System.out.println("Outer method...");
    }
    interface Demo{
        default void show(){
            System.out.println("Inner Interface method show");
        }
        default void display(){
            System.out.println("Inner Interface method display");
        }
        default void inner(){
            System.out.println("Inner Interface method inner..");
        }
    }
}
