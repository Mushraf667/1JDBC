
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    DBConnection db = new DBConnection();

    public boolean addEmployee(Employee emp) {

        String sql = "INSERT INTO employee (name, email, department, salary) VALUES (?, ?, ?, ?)";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getDepartment());
            ps.setDouble(4, emp.getSalary());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error adding employee: " + e.getMessage());
        }

        return false;
    }

    public List<Employee> getAllEmployees() {

        List<Employee> list = new ArrayList<>();

        String sql = "SELECT * FROM employee";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Employee emp = new Employee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );

                list.add(emp);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving employees: " + e.getMessage());
        }

        return list;
    }

    public Employee searchEmployee(int id) {

        String sql = "SELECT * FROM employee WHERE id = ?";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching employee: " + e.getMessage());
        }

        return null;
    }

    public boolean updateEmployee(Employee emp) {

        String sql = "UPDATE employee SET name = ?, email = ?, department = ? WHERE id = ?";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getDepartment());
            ps.setInt(4, emp.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error updating employee: " + e.getMessage());
        }

        return false;
    }

    public boolean updateSalary(int id, double salary) {

        String sql = "UPDATE employee SET salary = ? WHERE id = ?";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error updating salary: " + e.getMessage());
        }

        return false;
    }

    public boolean deleteEmployee(int id) {

        String sql = "DELETE FROM employee WHERE id = ?";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error deleting employee: " + e.getMessage());
        }

        return false;
    }

    public List<Employee> getEmployeesByDepartment(String department) {

        List<Employee> list = new ArrayList<>();

        String sql = "SELECT * FROM employee WHERE department = ?";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Employee emp = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                    );

                    list.add(emp);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving department employees: " + e.getMessage());
        }

        return list;
    }

    public Employee getHighestPaidEmployee() {

        String sql = "SELECT * FROM employee ORDER BY salary DESC LIMIT 1";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                return new Employee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error finding highest salary: " + e.getMessage());
        }

        return null;
    }

    public double getAverageSalary() {

        String sql = "SELECT AVG(salary) FROM employee";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (SQLException e) {
            System.out.println("Error calculating average salary: " + e.getMessage());
        }

        return 0.0;
    }
}
