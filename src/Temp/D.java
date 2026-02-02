package Temp;

public class D implements Parent1, Parent2{
    public void show(){
        Parent1.super.show();
        System.out.println("Hello");
    }

//    @Override
    public void display() {
//        Parent1.super()
        Parent2.super.display();
    }

    static void main() {
        D d = new D();
        d.show();
        d.display();
    }
}
