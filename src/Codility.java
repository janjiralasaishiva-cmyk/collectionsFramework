import java.util.*;
    static void main() {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        StringBuilder sb = new StringBuilder();
        boolean temp = false;
        int i;
        for(i = 0; i < s.length() - 1; i++){
            if(s.charAt(i) <= s.charAt(i + 1))
                sb.append(s.charAt(i));
            else{
                if(!temp) {
                    temp = true;
                }
                else {
                    break;
                }
            }
        }
        sb.append(s.substring(i,s.length()));
        if(!temp)
            sb.append(s.charAt(s.length() - 1));
        System.out.println(sb.toString());
    }
