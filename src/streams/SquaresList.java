package streams;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class SquaresList {
    static void main() {
        List<Integer> lis = List.of(1, 2, 3, 4, 5);
        List<Integer> squared = lis.stream().map(x -> x * x).collect(Collectors.toList());
        System.out.println(squared);
    }
}
