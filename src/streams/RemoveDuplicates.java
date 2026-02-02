package streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicates {
    static void main() {
        List<Integer> lis = List.of(1,2,3,4,5,1,2,3,4);
        List<Integer> res = lis.stream().distinct().collect(Collectors.toList());
        System.out.println(res);
    }
}
