import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();
        int choice = 0;
        do {
            System.out.println("1 Add Employee");
            System.out.println("2 View All Employees");
            System.out.println("3 Search Employee");
            System.out.println("4 Update Employee Details");
            System.out.println("5 Update Employee Salary");
            System.out.println("6 Delete Employee");
            System.out.println("7 Display Employees by Department");
            System.out.println("8 Display Highest Paid Employee");
            System.out.println("9 Display Average Salary");
            System.out.println("10 Exit");
            choice = readInt(sc, "Enter Your Choice: ");
            switch (choice) {
                case 1:
                    System.out.println("Enter Employee Name:");
                    String name = sc.nextLine();
                    System.out.println("Enter Email:");
                    String email = sc.nextLine();
                    System.out.println("Enter Department:");
                    String department = sc.nextLine();
                    double salary = readDouble(sc, "Enter Salary: ");
                    if (name.isBlank() || email.isBlank()
                            || department.isBlank() || salary < 0) {
                        System.out.println("Invalid employee details.");
                        break;
                    }
                    Employee emp = new Employee(
                        name, email, department, salary
                    );
                    if (service.addEmployee(emp)) {
                        System.out.println("Employee added successfully!");
                    } else {
                        System.out.println("Failed to add employee.");
                    }
                    break;
                case 2:
                    service.viewAllEmployees();
                    break;
                case 3:
                    int searchId = readInt(sc, "Enter Employee ID: ");
                    service.searchEmployee(searchId);
                    break;
                case 4:
                    int updateId = readInt(sc, "Enter Employee ID: ");
                    System.out.println("Enter New Name:");
                    String newName = sc.nextLine();
                    System.out.println("Enter New Email:");
                    String newEmail = sc.nextLine();
                    System.out.println("Enter New Department:");
                    String newDept = sc.nextLine();
                    if (newName.isBlank() || newEmail.isBlank()
                            || newDept.isBlank()) {
                        System.out.println("Invalid employee details.");
                        break;
                    }
                    Employee updatedEmp = new Employee(
                        updateId, newName, newEmail, newDept, 0
                    );
                    if (service.updateEmployee(updatedEmp)) {
                        System.out.println(
                            "Employee details updated successfully!"
                        );
                    } else {
                        System.out.println(
                            "Employee not found or update failed."
                        );
                    }
                    break;
                case 5:
                    int salaryId = readInt(sc, "Enter Employee ID: ");
                    double newSalary = readDouble(sc, "Enter New Salary: ");
                    if (newSalary < 0) {
                        System.out.println("Salary cannot be negative.");
                        break;
                    }
                    if (service.updateSalary(salaryId, newSalary)) {
                        System.out.println("Salary updated successfully!");
                    } else {
                        System.out.println(
                            "Employee not found or update failed."
                        );
                    }
                    break;
                case 6:
                    int deleteId = readInt(sc, "Enter Employee ID: ");
                    if (service.deleteEmployee(deleteId)) {
                        System.out.println("Employee deleted successfully!");
                    } else {
                        System.out.println(
                            "Employee not found or delete failed."
                        );
                    }
                    break;
                case 7:
                    System.out.println("Enter Department Name:");
                    String dept = sc.nextLine();
                    service.displayByDepartment(dept);
                    break;
                case 8:
                    service.displayHighestPaidEmployee();
                    break;
                case 9:
                    service.displayAverageSalary();
                    break;
                case 10:
                    System.out.println(
                        "Thank you for using Employee Management System!"
                    );
                    break;
                default:
                    System.out.println(
                        "Invalid choice! Please enter 1 to 10."
                    );
            }
        } while (choice != 10);
        sc.close();
    }
    private static int readInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Please enter a valid integer."
                );
            }
        }
    }
    private static double readDouble(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Please enter a valid number."
                );
            }
        }
   }
}