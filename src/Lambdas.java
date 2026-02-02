import java.util.function.Consumer;

class Printer {
    void print(String s) {
        System.out.println(s);
    }
}

public class Lambdas {
    static void main() {
        Printer p = new Printer();
        Consumer<String> c = p::print;
        c.accept("Hello");
    }
}
