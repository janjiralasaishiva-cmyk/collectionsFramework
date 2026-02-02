
package CollectionTemplates;
import java.util.Arrays;
class Stud implements Comparable<Stud> {
    private final int rollNo;
    private final String name;
    private final int marks;

    public Stud(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public int getMarks() { return marks; }

    // Natural ordering: marks desc, then name asc, then rollNo asc
    @Override
    public int compareTo(Stud other) {
        int byMarks = Integer.compare(other.marks, this.marks); // desc
        if (byMarks != 0) return byMarks;

        int byName = this.name.compareToIgnoreCase(other.name); // asc
        if (byName != 0) return byName;

        return Integer.compare(this.rollNo, other.rollNo); // asc
    }

    @Override
    public String toString() {
        return String.format("Stud{rollNo=%d, name='%s', marks=%d}", rollNo, name, marks);
    }
}

public class ComparableExample {
    public static void main(String[] args) {
        Stud[] Studs = {
                new Stud(101, "Ananya", 86),
                new Stud(102, "Ravi", 92),
                new Stud(103, "Meera", 92),
                new Stud(104, "Kiran", 70),
                new Stud(105, "Ravi", 92)
        };

        Arrays.sort(Studs); // uses Stud.compareTo

        System.out.println("Sorted array:");
        for (Stud s : Studs) {
            System.out.println(s);
        }
    }
}
