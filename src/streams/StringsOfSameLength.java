package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringsOfSameLength {
    static void main() {
        List<String> lis = Arrays.asList("Sai", "Sri");
        boolean res = lis.stream().map(String::length).distinct().count() == 1;
        System.out.println(res);
    }
}
