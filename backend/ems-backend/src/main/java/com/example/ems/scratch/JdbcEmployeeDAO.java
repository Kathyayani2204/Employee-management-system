package com.example.ems.scratch;

import java.sql.*;

public class JdbcEmployeeDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/ems_db";
    private static final String USER = "root";
    private static final String PASS = "yourpassword";

    public void printAllEmployees() throws SQLException {
        String sql = "SELECT id, name, email, salary FROM employees";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.printf("%d | %s | %s | %.2f%n",
                        rs.getInt("id"), rs.getString("name"),
                        rs.getString("email"), rs.getDouble("salary"));
            }
        }
    }

    public int insertEmployee(String name, String email, double salary) throws SQLException {
        String sql = "INSERT INTO employees (name, email, password, role, salary) VALUES (?, ?, 'temp', 'EMPLOYEE', ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setDouble(3, salary);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        }
        return -1;
    }
}