package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Divisibility {
    static void main() {
        List<Integer> lis = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 15);
        List<Integer> res = lis.stream().filter(x -> (x % 3 == 0 && x % 5 == 0)).collect(Collectors.toList());
        System.out.println(res);
    }
}
