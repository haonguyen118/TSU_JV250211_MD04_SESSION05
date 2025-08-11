package com.example.session05.repository;


import com.example.session05.model.entity.Student;
import com.example.session05.utils.ConnectionDB;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {
    public List<Student> findAll(String search, String sort) {
        Connection conn = null;
        CallableStatement callSt = null;
        List<Student> students = null;
        try {
            conn = ConnectionDB.getConnection();
            callSt = conn.prepareCall("{call find_all(?,?)}");
            callSt.setString(1, search);
            callSt.setString(2, sort);
            students = new ArrayList<>();
            ResultSet rs = callSt.executeQuery();
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setBirthDay(LocalDate.parse(rs.getString("birthday")));
                student.setAvgMark(Float.parseFloat(rs.getString("avgMark")));
                students.add(student);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, callSt);
        }
        return students;
    }

    public boolean save(Student student) {
        Connection conn = null;
        CallableStatement callSt = null;
        Boolean result = false;
        try {
            conn = ConnectionDB.getConnection();
            callSt = conn.prepareCall("{call create_student(?,?,?,?)}");
            callSt.setString(1, student.getName());
            callSt.setString(2, student.getEmail());
            callSt.setDate(3, java.sql.Date.valueOf(student.getBirthDay()));
            callSt.setFloat(4, student.getAvgMark());
            callSt.executeUpdate();
            result = true;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, callSt);
        }
        return result;
    }

    public static Student findById(int id) {
        Connection conn = null;
        CallableStatement callSt = null;
        Student student = null;
        try {
            conn = ConnectionDB.getConnection();
            callSt = conn.prepareCall("{call find_by_id(?)}");
            callSt.setInt(1, id);
            ResultSet rs = callSt.executeQuery();
            if (rs.next()) {
                student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setBirthDay(LocalDate.parse(rs.getString("birthday")));
                student.setAvgMark(rs.getFloat("avgMark"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, callSt);
        }
        return student;

    }

    public static int check_exist_student_email(String email) {
        Connection conn = null;
        CallableStatement callSt = null;
        int count = 0;
        try {
            conn = ConnectionDB.getConnection();
            callSt = conn.prepareCall("{call check_exist_email(?,?)}");
            callSt.setString(1, email);
            callSt.registerOutParameter(2, java.sql.Types.INTEGER);
            callSt.execute();
            count = callSt.getInt(2);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, callSt);
        }
        return count;
    }

    public static boolean update_student(Student student) {
        Connection conn = null;
        CallableStatement callSt = null;
        boolean result = false;
        try {
            conn = ConnectionDB.getConnection();
            callSt = conn.prepareCall("{call update_student(?,?,?,?,?)}");
            callSt.setInt(1, student.getId());
            callSt.setString(2, student.getName());
            callSt.setString(3, student.getEmail());
            callSt.setDate(4, java.sql.Date.valueOf(student.getBirthDay()));
            callSt.setFloat(5, student.getAvgMark());
            callSt.executeUpdate();
            result = true;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, callSt);
        }
        return result;
    }

    public static boolean delete_student(int id) {
        Connection conn = null;
        CallableStatement callSt = null;
        boolean result = false;
        try {
            conn = ConnectionDB.getConnection();
            callSt = conn.prepareCall("{call delete_student(?)}");
            callSt.setInt(1, id);
            callSt.executeUpdate();
            result = true;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, callSt);
        }
        return result;
    }
}


