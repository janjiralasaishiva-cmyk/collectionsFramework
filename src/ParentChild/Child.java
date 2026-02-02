package ParentChild;

public class Child{
    final Parent p = new Parent();
    public void drink(){
        p.drink();
    }
    public static void main() {
        Child c = new Child();
        c.drink();
//        c.smoke();
    }
}
