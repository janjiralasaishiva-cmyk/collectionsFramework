package streams;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class IntStreamToList {
    static void main() {
        IntStream intStream = IntStream.of(1,2,3,4,5,6);
        List<Integer> lis = intStream.boxed().collect(Collectors.toUnmodifiableList());
        System.out.println(lis);
    }
}
