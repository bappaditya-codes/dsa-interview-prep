import java.util.*;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public String toString() {
        return name + " : " + salary;
    }
}

public class SortEmployeeDescending {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Rahul", 50000),
                new Employee("Amit", 80000),
                new Employee("Priya", 70000)
        );

        employees.stream()
                .sorted(Comparator.comparingDouble(
                        Employee::getSalary).reversed())
                .forEach(System.out::println);
    }
}
