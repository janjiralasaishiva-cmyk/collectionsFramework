package CollectionTemplates;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

//class compareStringLength implements Comparator<String>{
//    @Override
//    public int compare(String x, String y){
//        return y.length() - x.length();
//    }
//}
class Student{
    public String name;
    public double gpa;
    public Student(String name, double cgpa){
        this.name = name;
        this.gpa = cgpa;
    }
    public String getName(){
        return name;
    }

    public int getLength(){
        return name.length();
    }
    public double getGpa() {
        return gpa;
    }
}
public class ComparatorExample {
    public static void main() {
        List<Student> s = new ArrayList<>();
        s.add(new Student("Zeke", 3.5));
        s.add(new Student("Bob", 3.7));
        s.add(new Student("Zack", 3.5));
        s.add(new Student("Akshith", 3.9));
//        Comparator<Student> comparator = Comparator.comparing(Student::getGpa);
        //Sort in Ascending order
//        s.sort(Comparator.comparing(Student::getGpa));
//        for(Student i : s)
//            System.out.println(i.getName()+" "+ i.getGpa());
        //Sort in Descending order
//        s.sort(Comparator.comparing(Student::getGpa).reversed().thenComparing(Student::getName));
//        for(Student i : s)
//            System.out.println(i.getName()+" "+ i.getGpa());
        // Here CGPA is sorted in descending order.If CGPA is same then the names of the student should be in descending order.
//        s.sort(Comparator.comparing(Student::getGpa).reversed().thenComparing((Student::getName), Comparator.reverseOrder()));
        // Here CGPA is sorted in descending order.If CGPA is same then the names of the student should be in descending order.
        s.sort(Comparator.comparing(Student::getGpa).reversed().thenComparing(Student::getLength).thenComparing((Student::getName), Comparator.reverseOrder()));
//        s.sort((a, b) -> {
//            if(b.getGpa() - a.getGpa() > 0)
//                return 1;
//            else if(b.getGpa() - a.getGpa() < 0)
//                return -1;
//            else   return 0;
//        });
        for(Student i : s)
            System.out.println(i.getName()+" "+ i.getGpa());
    }
}
