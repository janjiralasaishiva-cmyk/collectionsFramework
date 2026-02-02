package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SecondLargest {
    static void main() {
        List<Integer> lis = List.of(1,2,3,4,5,6,7,8,9);
        int[] ar = {1,2,3,4,5};
        List<Integer> res = Arrays.stream(ar).limit(3).boxed().collect(Collectors.toList());
        System.out.println(res);
    }
}
