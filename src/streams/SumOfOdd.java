package streams;

import java.util.Arrays;
import java.util.List;

public class SumOfOdd {
    static void main() {
        List<Integer> lis = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8,9);
//        Long sum = Long.valueOf(lis.stream().filter(x -> x % 2 == 1).reduce(0, (a, b) -> a + b));
//        System.out.println(sum);
        int sum = lis.stream().filter(x -> x % 2 == 1).mapToInt(Integer::intValue).sum();
        System.out.println(sum);
    }

}
