package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class evenNums {
    static void main() {
        List<Integer> lis = Arrays.asList(1,2,3,4,5,6,7,8);
        List<Integer> even = lis.stream().filter(x -> x % 2 == 0).collect(Collectors.toList());
        for(int i : even)
            System.out.println(i);
    }
}
