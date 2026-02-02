package streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReverseListOfStrings {
    static void main() {
        List<String> lis = Arrays.asList("shiva", "Sai", "Janjirala");
        Collections.reverse(lis);
        for(String s : lis)
            System.out.println(s);
    }
}
