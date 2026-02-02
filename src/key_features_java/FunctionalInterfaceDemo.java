package key_features_java;
import java.util.*;

// must have only one abstract method and any number of methods
// It can also be called as Single Abstract Method Interface (SAM Interface)
@FunctionalInterface
interface demo{
    int operate(int a, int b);
}
@FunctionalInterface
interface demo2{
    int operate(int a, int b);
}

public class FunctionalInterfaceDemo implements demo, demo2{
    @Override
    public int operate(int a, int b){
        return a + b;
    }
    static void main(String[] args) {
        // Using Lambda Expression
        demo d = (a, b) ->  { return a + b; };
        demo2 d2 = (a, b) -> { return a - b; };
        System.out.println(d.operate(10, 20));
        System.out.println(d2.operate(10, 20));
    }
}

