package streams;

import java.util.List;
import java.util.OptionalDouble;

public class Average {
    static void main() {
        List<Integer> lis = List.of(1,2,3,4,5);
        OptionalDouble average = lis.stream().mapToDouble(Integer::doubleValue).average();
        Double res = average.getAsDouble();
        System.out.println(res);
    }
}
