package Inner_Interfaces;

public class InterfacesExample implements InterfaceInInterface,
        InterfaceInInterface.Demo{
    public void show(){
        InterfaceInInterface.super.show();
        InterfaceInInterface.Demo.super.show();
    }
    public void display(){
        InterfaceInInterface.super.display();
        InterfaceInInterface.Demo.super.display();
    }
    static void main(String[] args) {
        InterfacesExample ex = new InterfacesExample();
        ex.show();
        ex.display();
        ex.inner();
        ex.outer();
    }
}
