import java.util.*;
import java.io.*;

// Employee Class (OOP)
class Employee implements Serializable {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getSalary() { return salary; }

    public void setName(String name) { this.name = name; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Salary: ₹" + salary;
    }
}

// Service Class
class EmployeeService {
    private ArrayList<Employee> employees = new ArrayList<>();
    private final String FILE_NAME = "employees.dat";

    // Add Employee
    public void addEmployee(Employee emp) {
        for (Employee e : employees) {
            if (e.getId() == emp.getId()) {
                System.out.println("❌ Employee ID already exists!");
                return;
            }
        }
        employees.add(emp);
        System.out.println("✅ Employee added successfully!");
    }

    // View Employees
    public void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("⚠ No employees found.");
            return;
        }
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    // Search Employee
    public Employee searchEmployee(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    // Update Employee
    public void updateEmployee(int id, String name, double salary) {
        Employee emp = searchEmployee(id);
        if (emp != null) {
            emp.setName(name);
            emp.setSalary(salary);
            System.out.println("✅ Employee updated!");
        } else {
            System.out.println("❌ Employee not found.");
        }
    }

    // Delete Employee
    public void deleteEmployee(int id) {
        Employee emp = searchEmployee(id);
        if (emp != null) {
            employees.remove(emp);
            System.out.println("🗑 Employee deleted!");
        } else {
            System.out.println("❌ Employee not found.");
        }
    }

    // Sort by Salary
    public void sortBySalary() {
        employees.sort(Comparator.comparingDouble(Employee::getSalary));
        System.out.println("📊 Sorted by salary.");
    }

    // Sort by Name
    public void sortByName() {
        employees.sort(Comparator.comparing(Employee::getName));
        System.out.println("📊 Sorted by name.");
    }

    // Save to File
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(employees);
            System.out.println("💾 Data saved!");
        } catch (IOException e) {
            System.out.println("❌ Error saving data.");
        }
    }

    // Load from File
    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            employees = (ArrayList<Employee>) ois.readObject();
            System.out.println("📂 Data loaded!");
        } catch (Exception e) {
            System.out.println("⚠ No previous data found.");
        }
    }
}

// Main Class
public class EmployeeManagementSystem {
    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeService service = new EmployeeService();

    public static void main(String[] args) {
        service.loadFromFile();

        while (true) {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Sort by Salary");
            System.out.println("7. Sort by Name");
            System.out.println("8. Save & Exit");

            int choice = getValidInt();

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> service.viewEmployees();
                case 3 -> searchEmployee();
                case 4 -> updateEmployee();
                case 5 -> deleteEmployee();
                case 6 -> service.sortBySalary();
                case 7 -> service.sortByName();
                case 8 -> {
                    service.saveToFile();
                    System.out.println("👋 Exiting...");
                    return;
                }
                default -> System.out.println("⚠ Invalid choice!");
            }
        }
    }

    private static void addEmployee() {
        System.out.print("Enter ID: ");
        int id = getValidInt();

        System.out.print("Enter Name: ");
        String name = scanner.next();

        System.out.print("Enter Salary: ");
        double salary = getValidDouble();

        service.addEmployee(new Employee(id, name, salary));
    }

    private static void searchEmployee() {
        System.out.print("Enter ID to search: ");
        int id = getValidInt();

        Employee emp = service.searchEmployee(id);
        if (emp != null) System.out.println(emp);
        else System.out.println("❌ Employee not found.");
    }

    private static void updateEmployee() {
        System.out.print("Enter ID to update: ");
        int id = getValidInt();

        System.out.print("Enter new Name: ");
        String name = scanner.next();

        System.out.print("Enter new Salary: ");
        double salary = getValidDouble();

        service.updateEmployee(id, name, salary);
    }

    private static void deleteEmployee() {
        System.out.print("Enter ID to delete: ");
        int id = getValidInt();

        service.deleteEmployee(id);
    }

    private static int getValidInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("⚠ Enter valid number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static double getValidDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("⚠ Enter valid salary: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}
