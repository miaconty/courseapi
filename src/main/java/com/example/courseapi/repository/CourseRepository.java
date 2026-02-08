package com.example.courseapi.repository;

import com.example.courseapi.model.*;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {

    // POST: Создание
    public void create(Course course) throws SQLException {
        String sql = "INSERT INTO courses (name, credits, instructor_id, course_type, platform_url, room_number) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, course.getName());
            stmt.setInt(2, course.getCredits());
            stmt.setInt(3, course.getInstructor().getId());
            if (course instanceof OnlineCourse oc) {
                stmt.setString(4, "ONLINE");
                stmt.setString(5, oc.getPlatformUrl());
                stmt.setNull(6, Types.VARCHAR);
            } else {
                stmt.setString(4, "ON_CAMPUS");
                stmt.setNull(5, Types.VARCHAR);
                stmt.setString(6, ((OnCampusCourse) course).getRoomNumber());
            }
            stmt.executeUpdate();
        }
    }

    // GET: Получение всех
    public List<Course> findAll() throws SQLException {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Instructor instructor = new Instructor(rs.getInt("instructor_id"), "Staff", "staff@univ.edu");
                if ("ONLINE".equals(rs.getString("course_type"))) {
                    courses.add(new OnlineCourse(rs.getInt("id"), rs.getString("name"), rs.getInt("credits"), instructor, rs.getString("platform_url")));
                } else {
                    courses.add(new OnCampusCourse(rs.getInt("id"), rs.getString("name"), rs.getInt("credits"), instructor, rs.getString("room_number")));
                }
            }
        }
        return courses;
    }

    // PUT: Обновление
    public void update(int id, Course course) throws SQLException {
        String sql = "UPDATE courses SET name = ?, credits = ?, platform_url = ?, room_number = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, course.getName());
            stmt.setInt(2, course.getCredits());
            if (course instanceof OnlineCourse oc) {
                stmt.setString(3, oc.getPlatformUrl());
                stmt.setNull(4, Types.VARCHAR);
            } else {
                stmt.setNull(3, Types.VARCHAR);
                stmt.setString(4, ((OnCampusCourse) course).getRoomNumber());
            }
            stmt.setInt(5, id);
            stmt.executeUpdate();
        }
    }

    // DELETE: Удаление
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM courses WHERE id = ?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
