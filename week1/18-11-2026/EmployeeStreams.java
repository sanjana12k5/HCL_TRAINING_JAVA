import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// 18 Nov 2026 - Employee data processing with streams

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return id + " " + name + " (" + department + ") Rs." + salary;
    }
}

public class EmployeeStreams {

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Ravi", "IT", 65000),
                new Employee(2, "Priya", "HR", 38000),
                new Employee(3, "Kiran", "IT", 82000),
                new Employee(4, "Lakshmi", "Finance", 54000),
                new Employee(5, "Suresh", "HR", 42000));

        System.out.println("Salary > 50000:");
        employees.stream().filter(e -> e.getSalary() > 50000).forEach(System.out::println);

        System.out.println("\nNames sorted: "
                + employees.stream().map(Employee::getName).sorted().collect(Collectors.toList()));

        Map<String, Double> avgByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println("Average salary by department: " + avgByDept);

        employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .ifPresent(e -> System.out.println("Highest paid: " + e));

        Map<Boolean, List<String>> partition = employees.stream()
                .collect(Collectors.partitioningBy(e -> e.getSalary() >= 50000,
                        Collectors.mapping(Employee::getName, Collectors.toList())));
        System.out.println("50k+ : " + partition.get(true) + " | below: " + partition.get(false));
    }
}
