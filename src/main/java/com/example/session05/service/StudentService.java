package com.example.session05.service;

import com.example.session05.model.entity.Student;
import com.example.session05.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getStudents(String search, String sort) {
        return studentRepository.findAll(search, sort);
    }

    public boolean addStudent(Student student) {
        boolean result = false;
        int count = 0;
        try {
            count = StudentRepository.check_exist_student_email(student.getEmail());
            if (count == 0) {
                studentRepository.save(student);
                result = true;
            } else {
                System.out.println("Email already exist");

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public boolean updateStudent(Student student) {
        return StudentRepository.update_student(student);
    }

    public static Student findById(int id) {
        return StudentRepository.findById(id);
    }

    public boolean deleteStudent(int id) {
        return StudentRepository.delete_student(id);
    }

}
