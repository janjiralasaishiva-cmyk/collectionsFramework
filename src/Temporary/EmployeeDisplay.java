package Temporary;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class EmployeeDisplay {
    static void main() {
        List<Employee> employeeList = new ArrayList<Employee>();

        employeeList.add(new Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
        employeeList.add(new Employee(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
        employeeList.add(new Employee(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
        employeeList.add(new Employee(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0));
        employeeList.add(new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
        employeeList.add(new Employee(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
        employeeList.add(new Employee(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
        employeeList.add(new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
        employeeList.add(new Employee(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0));
        employeeList.add(new Employee(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5));
        employeeList.add(new Employee(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0));
        employeeList.add(new Employee(222, "Nitin Joshi", 25, "Male", "Product Development", 2016, 28200.0));
        employeeList.add(new Employee(233, "Jyothi Reddy", 27, "Female", "Account And Finance", 2013, 21300.0));
        employeeList.add(new Employee(244, "Nicolus Den", 24, "Male", "Sales And Marketing", 2017, 10700.5));
        employeeList.add(new Employee(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0));
        employeeList.add(new Employee(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0));
        employeeList.add(new Employee(277, "Anuj Chettiar", 31, "Male", "Product Development", 2012, 35700.0));

        System.out.println(LocalDate.now().getYear());
//        Long maleCount = employeeList.stream().filter(e -> e.getGender().equals("Male")).count();
//        Long femaleCount = employeeList.stream().filter(e -> e.getGender().equals("Female")).count();
        // Find total male and female employees
        Map<String, Long> mp = employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
        // Find average age of male and female
        Map<String, Double> mp2 = employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getAge)));
        System.out.println(mp2);
        // Find names of all employees who have joined after 2015
        List<String> ans = employeeList.stream().filter(e -> e.getYearOfJoining() > 2015).collect(Collectors.mapping(Employee::getName, Collectors.toList()));
        System.out.println(ans);
        //        System.out.println(maleCount);
//        System.out.println(femaleCount);
        System.out.println(mp);
        // Youngest male in the product Development
        Optional<Employee> res = employeeList.stream().filter(e -> e.getGender().equals("Male") && e.getDepartment().equals("Product Development")).min(Comparator.comparingInt(Employee::getAge));
        System.out.println(res.get().getName());
        // Separate the employees who are younger or equal to 25 from who are older than 25.
        List<List<Employee>> list = employeeList.stream().collect(Collectors.partitioningBy(e -> e.getAge() >= 25)).entrySet().stream().map(Map.Entry::getValue).toList();
        System.out.println(list);


        //Most working experience in the organization
        Employee l = employeeList.stream().min(Comparator.comparingInt(Employee::getYearOfJoining)).orElseThrow(null);
        System.out.println(l);


        Employee e = employeeList.stream().sorted(Comparator.comparingInt(Employee::getYearOfJoining)).findFirst().orElse(null);
        System.out.println(e);

        // Maximum Salary and minimum salary
        Employee minimumSalary = employeeList.stream().min(Comparator.comparingDouble(Employee::getSalary)).orElseThrow(null);
        System.out.println(minimumSalary.getName()+" "+minimumSalary.getSalary());

        Employee maxSalary = employeeList.stream().max(Comparator.comparingDouble(Employee::getSalary)).orElseThrow(null);
        System.out.println(maxSalary.getName() + " " +maxSalary.getSalary());


        List<String> page1 = Arrays.asList("java", "streams", "guide", "java", "programming");
        List<String> page2 = Arrays.asList("search", "engine", "tutorial", "java");
        List<String> page3 = Arrays.asList("coding", "is", "fun", "java", "java", "java");
        List<String> page4 = Arrays.asList("python", "is", "also", "popular");
        List<List<String>> allPages = Arrays.asList(page1, page2, page3, page4);
        String searchTerm = "java";

//        Map<Boolean, Long> collect = allPages.stream().filter(e-> e.stream())
    }
}
