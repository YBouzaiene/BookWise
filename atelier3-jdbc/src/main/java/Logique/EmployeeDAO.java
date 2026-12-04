package Logique;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** DAO JDBC sur la table demo.employee (cf. sql/bookwise-init.sql). */
public class EmployeeDAO {

    public void create(Employee e) throws SQLException {
        String sql = "INSERT INTO employee (EmpID, EmpName, EmpAge, EmpDept) VALUES (?, ?, ?, ?)";
        try (Connection c = jdbcDemo.DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, e.getEmpID());
            ps.setString(2, e.getEmpName());
            ps.setInt(3, e.getEmpAge());
            ps.setString(4, e.getEmpDept());
            ps.executeUpdate();
        }
    }

    public Employee findById(int id) throws SQLException {
        String sql = "SELECT EmpID, EmpName, EmpAge, EmpDept FROM employee WHERE EmpID = ?";
        try (Connection c = jdbcDemo.DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public List<Employee> findAll() throws SQLException {
        String sql = "SELECT EmpID, EmpName, EmpAge, EmpDept FROM employee ORDER BY EmpID";
        List<Employee> list = new ArrayList<>();
        try (Connection c = jdbcDemo.DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public void update(Employee e) throws SQLException {
        String sql = "UPDATE employee SET EmpName = ?, EmpAge = ?, EmpDept = ? WHERE EmpID = ?";
        try (Connection c = jdbcDemo.DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.getEmpName());
            ps.setInt(2, e.getEmpAge());
            ps.setString(3, e.getEmpDept());
            ps.setInt(4, e.getEmpID());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM employee WHERE EmpID = ?";
        try (Connection c = jdbcDemo.DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Employee map(ResultSet rs) throws SQLException {
        return new Employee(
                rs.getInt("EmpID"),
                rs.getString("EmpName"),
                rs.getInt("EmpAge"),
                rs.getString("EmpDept"));
    }
}
