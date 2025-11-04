import java.util.*;
import java.util.stream.*;
import java.util.Comparator;

class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String toString() {
        return name + " (Age: " + age + ", Salary: " + salary + ")";
    }
}

class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return name + " - " + marks + "%";
    }
}

class Product {
    String name;
    double price;
    String category;

    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String toString() {
        return name + " (" + category + "): " + price;
    }
}

public class LambdaStreamExamples {

    public static void main(String[] args) {

        // Part (a)
        System.out.println("=== Employee Sorting ===");
        List<Employee> employees = Arrays.asList(
                new Employee("John", 30, 55000),
                new Employee("Alice", 25, 72000),
                new Employee("Bob", 28, 50000),
                new Employee("David", 35, 85000)
        );

        employees.sort((e1, e2) -> e1.name.compareTo(e2.name));
        System.out.println("Sorted by Name: " + employees);

        employees.sort((e1, e2) -> Integer.compare(e1.age, e2.age));
        System.out.println("Sorted by Age: " + employees);

        employees.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));
        System.out.println("Sorted by Salary: " + employees);

        // Part (b)
        System.out.println("\n=== Student Filtering and Sorting ===");
        List<Student> students = Arrays.asList(
                new Student("Riya", 82),
                new Student("Aman", 68),
                new Student("Kiran", 90),
                new Student("Rohit", 74)
        );

        List<String> topStudents = students.stream()
                .filter(s -> s.marks > 75)
                .sorted(Comparator.comparingDouble(s -> s.marks))
                .map(s -> s.name)
                .collect(Collectors.toList());

        System.out.println("Students scoring above 75%: " + topStudents);

        // Part (c)
        System.out.println("\n=== Product Stream Operations ===");
        List<Product> products = Arrays.asList(
                new Product("Laptop", 80000, "Electronics"),
                new Product("Phone", 60000, "Electronics"),
                new Product("Shoes", 3000, "Fashion"),
                new Product("Jacket", 5000, "Fashion"),
                new Product("TV", 40000, "Electronics")
        );

        Map<String, List<Product>> groupedByCategory = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));

        System.out.println("Grouped by Category: " + groupedByCategory);

        Map<String, Optional<Product>> mostExpensiveByCategory = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ));

        System.out.println("Most Expensive Product by Category: " + mostExpensiveByCategory);

        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));

        System.out.println("Average Price of all products: " + avgPrice);
    }
}

