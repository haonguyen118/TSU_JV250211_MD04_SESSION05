package com.example.session05.controller;


import com.example.session05.model.entity.Student;
import com.example.session05.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping
    public String findAll(@RequestParam(required = false, name = "search") String search,
    @RequestParam(required = false, name = "sort" , defaultValue = "ASC") String sort,
                               Model model) {
        List<Student> studentList = studentService.getStudents(search,sort);
        model.addAttribute("studentList",studentList);
        model.addAttribute("search",search);
        model.addAttribute("sort",sort);
        return "students";
    }
    @GetMapping("/addStudent")
    public String addStudent(Model model) {
        model.addAttribute("student",new Student());
        return "addStudent";
    }
    @PostMapping("/addStudent")
    public String addStudent(@ModelAttribute Student student, RedirectAttributes redirectAttributes) {
        boolean result = studentService.addStudent(student);
        if(result){
            redirectAttributes.addFlashAttribute("message", "Thêm sinh viên thành công");
        }else {
            redirectAttributes.addFlashAttribute("message", "Xảy ra lỗi trong quá trình thực hiện.");

        }
        return "redirect:/students";
    }
    @GetMapping("/update/{id}")
    public String showUpdateStudentForm(@PathVariable int id, Model model) {
        Student student = StudentService.findById(id);
        model.addAttribute("student",student);
        return "updateStudent";
    }
    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable int id, @ModelAttribute Student student, RedirectAttributes redirectAttributes) {
        student.setId(id);
        boolean result = studentService.updateStudent(student);
        if(result){
            redirectAttributes.addFlashAttribute("message", "Cập nhật thành công");

        }else {
            redirectAttributes.addFlashAttribute("message", "Có lỗi trong quá trình cập nhật");
        }
        return "redirect:/students";
    }
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }
}
