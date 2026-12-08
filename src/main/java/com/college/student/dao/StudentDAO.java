package com.college.student.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.college.student.model.Student;
import com.college.student.util.DBUtil;

public class StudentDAO {

    public List<Student> findAll() throws SQLException {
        List<Student> student_list = new ArrayList<>();
        String sql_query = "SELECT id, name, email FROM students ORDER BY id ASC";

        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql_query);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                Student st =new Student(id, name, email);

                student_list.add(st);
            }
        } catch (Exception e) {
            throw new SQLException("Error retrieving students from database", e);
        }
        return student_list;
    }

    public void save(Student student) {
        String sql_query = "INSERT INTO students (name, email) VALUES (?, ?)";

        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql_query);
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Student findById(int id) throws SQLException {
        String sql = "SELECT id, name, email FROM students WHERE id = ?";

        try {
            Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            // Bind the integer id to the 1st "?" placeholder
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email")
                    );
                }
            }
        }catch (Exception e) {
            e.printStackTrace();
            throw new SQLException("Error retrieving student with ID " + id, e);
        }
        return null;
    }

    public void update(Student student) throws Exception {
        String sql = "UPDATE students SET name = ?, email = ? WHERE id = ?";

        try {
            Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getId());
            ps.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int deleteId) throws Exception {
        String sql = "DELETE FROM students WHERE id = ?";

        try {
            Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, deleteId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
