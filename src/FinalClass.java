import java.util.Date;

public final class FinalClass {

    // 1️⃣ All fields are private and final
    private final String name;
    private final int age;
    private final Date dob; // mutable field

    // 2️⃣ Constructor initializes all fields
    public FinalClass(String name, int age, Date dob) {
        this.name = name;
        this.age = age;
        // 3️⃣ Defensive copy to protect mutable Date
        this.dob = new Date(dob.getTime());
    }

    // 4️⃣ Only getters, no setters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Date getDob() {
        // 5️⃣ Return a defensive copy
        return new Date(dob.getTime());
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + ", dob=" + dob + "}";
    }
        public static void main(String[] args) {
            Date birthDate = new Date(100, 0, 1); // Jan 1, 2000
            FinalClass p = new FinalClass("Sai", 25, birthDate);

            System.out.println(p);

            // Attempt to change mutable Date
            birthDate.setYear(120);
            System.out.println("After modifying original Date: " + p);

            // Attempt to modify via getter
            Date dobFromGetter = p.getDob();
            dobFromGetter.setYear(120);
            System.out.println("After modifying getter Date: " + p);
        }

}

