public class StringMethods {
    static void main() {
        String s1 = "Sai";
        String s2 = new String("Sai");
//        String s3 = s2.intern();
        if(s1 == s2){
            System.out.println("s1 == s2");
        }
        else{
            System.out.println("s1 != s3");
        }
    }
}
