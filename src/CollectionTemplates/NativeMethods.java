package CollectionTemplates;
import java.util.*;
class Demo{
    protected native void show();
}
public class NativeMethods extends Demo {
    @Override
    public void show(){
        System.out.println("Native methods can be overridden");
    }
    public static void main(String[] args) {
        NativeMethods nm = new NativeMethods();
        nm.show();
    }
}
