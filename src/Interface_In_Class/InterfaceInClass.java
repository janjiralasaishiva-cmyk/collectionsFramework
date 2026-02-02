package Interface_In_Class;

final class InterfaceInClass {

    private interface Inner{
        default void print(){
            System.out.println("inner interface");
        }
    }
    interface D extends Inner{
    }
}
