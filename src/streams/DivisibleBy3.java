package streams;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DivisibleBy3 {
    static void main() {
        Optional<Integer> res = IntStream.rangeClosed(100, 200).boxed().map(i -> i * 2).filter(i -> i % 3 == 0).findFirst();
        System.out.println(res.get());
    }
}
