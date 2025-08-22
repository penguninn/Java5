package com.study.controller;

import java.util.List;

import com.study.model.Student;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentController {

    @GetMapping("/students")
    public String getStudents(Model model) {
        List<Student> students = List.of(
            new Student(1, "Dai", 7.7),
            new Student(2, "DAvid", 8.0),
            new Student(3, "Minh", 9.5)
        );
        model.addAttribute("students", students);
        return "index";
    }
}
