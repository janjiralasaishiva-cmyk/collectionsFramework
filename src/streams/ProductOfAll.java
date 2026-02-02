package streams;

import java.util.List;

public class ProductOfAll {
    static void main() {
        List<Integer> lis = List.of(1,2,3,4,5);
        long product = lis.stream().mapToInt(Integer::intValue).reduce(1, (a, b) -> (a * b));
        System.out.println(product);
    }
}
