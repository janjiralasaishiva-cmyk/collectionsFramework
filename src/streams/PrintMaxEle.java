package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PrintMaxEle {
    static void main() {
        List<Integer> lis = Arrays.asList(1,2,3,4,5,6,7,8,9);
        int maxEle = lis.stream().mapToInt(Integer::intValue).max().orElseThrow();
        System.out.println(maxEle);
    }
}
