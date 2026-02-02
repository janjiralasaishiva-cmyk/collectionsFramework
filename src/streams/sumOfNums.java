package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class sumOfNums {
    static void main() {
        //using arrays
        int[] ar = new int[5];
        for(int i = 0; i < 5; i++)
            ar[i] = i;
        int sum = Arrays.stream(ar).sum();
        System.out.println(sum);
        //using list
        List<Integer> lis = Arrays.asList(1,2,3,4,5);
        int Sum = lis.stream().mapToInt(Integer::intValue).sum();
        System.out.println(Sum);
    }
}
