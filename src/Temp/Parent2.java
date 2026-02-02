package Temp;

public interface Parent2 {
    void show();
    default void display(){
        System.out.println("Parent2");
    }
}
