package Interface_In_Class;

public class Example {
    static void main() {
        InterfaceInClass.D in = new InterfaceInClass.D() {
            @Override
            public void print() {
                InterfaceInClass.D.super.print();
            }
        };
        in.print();
    }
}
