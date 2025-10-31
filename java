import java.util.*;

// Employee class
class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Salary: " + salary;
    }
}

// Thread for loading employee data
class DataLoader extends Thread {
    private List<Employee> employees;

    DataLoader(List<Employee> employees) {
        this.employees = employees;
    }

    public void run() {
        System.out.println("Loading employee data...");
        try {
            Thread.sleep(1000); // Simulate delay
            employees.add(new Employee(101, "Alice", 55000));
            employees.add(new Employee(102, "Bob", 72000));
            employees.add(new Employee(103, "Charlie", 48000));
            employees.add(new Employee(104, "Diana", 91000));
            System.out.println("Data loaded successfully!\n");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

// Thread for processing employee data
class DataProcessor extends Thread {
    private List<Employee> employees;

    DataProcessor(List<Employee> employees) {
        this.employees = employees;
    }

    public void run() {
        System.out.println("Processing employee data...");
        synchronized (employees) {
            // Sort by salary (descending)
            employees.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));

            // Filter employees with salary > 50,000
            List<Employee> highEarners = new ArrayList<>();
            for (Employee e : employees) {
                if (e.salary > 50000) {
                    highEarners.add(e);
                }
            }

            // Display results
            System.out.println("\nHigh earning employees (Salary > 50000):");
            for (Employee e : highEarners) {
                System.out.println(e);
            }
        }
    }
}

// Main class
public class EmployeeManagementSystem {
    public static void main(String[] args) {
        List<Employee> employees = Collections.synchronizedList(new ArrayList<>());

        DataLoader loader = new DataLoader(employees);
        DataProcessor processor = new DataProcessor(employees);

        loader.start();
        try {
            loader.join();  // Wait for loading to finish
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        processor.start();
    }
}
