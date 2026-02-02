package streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UpperCase {
    static void main() {
        List<String> lis = List.of("sai", "shiva", "krishn");
        List<String> ans = lis.stream().map(s -> s.toUpperCase()).collect(Collectors.toList());
        System.out.println(ans);
    }
}
