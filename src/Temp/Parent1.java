package Temp;

public interface Parent1 {
    default void show(){
        System.out.println("Parent1 show");
    }
    default void display(){
        System.out.println("Parent1");
    }
}
