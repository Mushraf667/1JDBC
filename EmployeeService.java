import java.util.List;
public class EmployeeService {
    private EmployeeDAO dao = new EmployeeDAO();
    public boolean addEmployee(Employee emp) {
        return dao.addEmployee(emp);
    }
    public void viewAllEmployees() {
        List<Employee> list = dao.getAllEmployees();
        if (list.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            for (Employee emp : list) {
                System.out.println(emp);
            }
        }
    }
    public void searchEmployee(int id) {
        Employee emp = dao.searchEmployee(id);
        if (emp != null) {
            System.out.println(emp);
        } else {
            System.out.println("Employee not found.");
        }
    }
    public boolean updateEmployee(Employee emp) {
        return dao.updateEmployee(emp);
    }
    public boolean updateSalary(int id, double salary) {
        return dao.updateSalary(id, salary);
    }
    public boolean deleteEmployee(int id) {
        return dao.deleteEmployee(id);
    }
    public void displayByDepartment(String department) {
        List<Employee> list = dao.getEmployeesByDepartment(department);
        if (list.isEmpty()) {
            System.out.println("No employees found in this department.");
        } else {
            for (Employee emp : list) {
                System.out.println(emp);
            }
        }
    }
    public void displayHighestPaidEmployee() {
        Employee emp = dao.getHighestPaidEmployee();
        if (emp != null) {
            System.out.println("Highest Paid Employee:");
            System.out.println(emp);
        } else {
            System.out.println("No employee records found.");
        }
    }
    public void displayAverageSalary() {
        double avg = dao.getAverageSalary();
        System.out.printf("Average Salary: %.2f%n", avg);
    }
}