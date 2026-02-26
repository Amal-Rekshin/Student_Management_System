package dao;

import model.Student;
import db.DBConnection;
import java.sql.*;
import java.util.*;

public class StudentDAO {

    public boolean addStudent(Student s) {
        String query = "INSERT INTO students VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getCourse());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error Adding: " + e.getMessage());
        }
        return false;
    }

    public boolean updateStudent(Student s) {
        String query = "UPDATE students SET name=?, age=?, course=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getCourse());
            ps.setInt(4, s.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error Updating: " + e.getMessage());
        }
        return false;
    }

    public boolean deleteStudent(int id) {
        String query = "DELETE FROM students WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error Deleting: " + e.getMessage());
        }
        return false;
    }

    public Student getStudent(int id) {
        String query = "SELECT * FROM students WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course")
                );
            }

        } catch (Exception e) {
            System.out.println("Error Searching: " + e.getMessage());
        }
        return null;
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                students.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error Fetching: " + e.getMessage());
        }

        return students;
    }
}