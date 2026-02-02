//record Template(int x, int y){
//    // Canonical Constructor
////    public Template(int x, int y){
////        if(x < 0 || y < 0)
////            throw new IllegalArgumentException("Number cannot be empty");
////        this.x = x;
////        this.y = y;
////    }
//    // Compact constructor
//    public Template{
//        if(x < 0 || y < 0)
//            throw new IllegalArgumentException("Number cannot be negative.");
//    }
//}

record User(String name, int age, String email) {

    public User(String name, int age, String email) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name required");

        if (age <= 0)
            throw new IllegalArgumentException("Invalid age");
        this.name = name;
        this.age = age;
        this.email = email.toLowerCase(); // normalization
    }
}


public class RecordExample {
    static void main() {
        User u = new User("Shiv", 20, "sai@gmail.com");
        System.out.println(u.name());
        System.out.println(u.age());
        System.out.println(u.email());

    }
}
