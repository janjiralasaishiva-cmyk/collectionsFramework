package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemovesNull {
    static void main() {
        List<String> lis = Arrays.asList(null, "Sai", null, "Shiva", null);
        List<String> res = lis.stream().filter(x -> x != null).collect(Collectors.toList());
        for(String s: res)
            System.out.println(s);
    }
}
