package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctOdd {
    static void main() {
        List<Integer> lis = Arrays.asList(1, 2, 3, 4, 5, 1, 2, 3, 4, 5);
        List<Integer> ans = lis.stream().filter(x -> x % 2 == 1).distinct().collect(Collectors.toList());
        for(int i : ans)
            System.out.println(i);
    }
}
