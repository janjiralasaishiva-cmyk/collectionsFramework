package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PrimeNums {
    static boolean isPrime(int n){
        if(n <= 1)
            return false;
        for(int i = 2; i <= Math.sqrt(n); i++){
            if(n % i == 0)
                return false;
        }
        return true;
    }
    static void main() {
        List<Integer> lis = Arrays.asList(2,3,4,5,6,7,8,9);
        List<Integer> ans = lis.stream().filter(PrimeNums::isPrime).collect(Collectors.toList());
        System.out.println(ans);
    }
}
