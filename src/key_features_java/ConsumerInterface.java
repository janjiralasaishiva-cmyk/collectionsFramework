package key_features_java;
import java.util.ArrayList;
import java.util.List;
import java.util.function.*;

public class ConsumerInterface {
    public static void main() {
        Consumer<List<Integer>> c = (List<Integer> lis) -> {
            for(int i : lis)
                System.out.println("Value: " + i);
        };
        List<Integer> l = new ArrayList<>();
        l.add(10);
        l.add(20);
        l.add(30);
        l.add(40);
        l.add(50);
        c.accept(l);
    }
}
