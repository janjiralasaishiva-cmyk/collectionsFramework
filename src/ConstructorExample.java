class Demo{
    private int x;
    private String name;
    Demo(int x){
        this.x = x;
    }
    Demo(String name){
        this.name = name;
    }
    Demo(int x, String name){
        this.x = x;
        this.name = name;
    }
    public String getName(){
        System.out.println(name);
        return name;
    }
    public int getValue(){
        System.out.println(x);
        return x;
    }
}

public class ConstructorExample {
    static void main() {
        Demo d1 = new Demo(10);
        Demo d2 = new Demo("shiv");
        d2 = new Demo(d1.getValue(), d2.getName());
        d1.getName();
        d1.getValue();
        d2.getName();
        d2.getValue();
        d1.getValue();
    }
}
