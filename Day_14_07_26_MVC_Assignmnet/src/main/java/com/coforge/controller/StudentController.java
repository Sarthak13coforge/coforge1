package com.coforge.controller;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.coforge.entities.Student;

import jakarta.annotation.PostConstruct;

@Controller
public class StudentController {

    private static final ArrayList<Student> studentList = new ArrayList<>();

    @PostConstruct
    public void init() {

        studentList.add(new Student(101, "Lokesh", "B.Tech", "CSE", "Delhi", "9876543210", 55000));
        studentList.add(new Student(102, "Rahul", "B.Tech", "IT", "Noida", "9876543211", 52000));
        studentList.add(new Student(103, "Amit", "BCA", "Computer", "Lucknow", "9876543212", 40000));
        studentList.add(new Student(104, "Priya", "MCA", "Computer", "Kanpur", "9876543213", 65000));
        studentList.add(new Student(105, "Neha", "B.Sc", "Mathematics", "Agra", "9876543214", 30000));
        studentList.add(new Student(106, "Rohit", "MBA", "Finance", "Jaipur", "9876543215", 70000));
        studentList.add(new Student(107, "Ankit", "B.Com", "Commerce", "Dehradun", "9876543216", 28000));
        studentList.add(new Student(108, "Pooja", "M.Tech", "ECE", "Chandigarh", "9876543217", 80000));
        studentList.add(new Student(109, "Simran", "B.Tech", "Mechanical", "Pune", "9876543218", 50000));
        studentList.add(new Student(110, "Karan", "BBA", "Management", "Mumbai", "9876543219", 35000));
    }

    // ================== LIST ==================

    @RequestMapping("/student")
    public ModelAndView getAllStudents() {

        ModelAndView mv = new ModelAndView();

        mv.addObject("studentList", studentList);
        mv.setViewName("list");

        return mv;
    }

    // ================== ADD ==================

    @RequestMapping("/student/add")
    public String addStudentForm(Model model) {

        model.addAttribute("student", new Student());

        return "add-student";
    }

    @RequestMapping(value = "/student/create", method = RequestMethod.POST)
    public String createStudent(@ModelAttribute Student student) {

        studentList.add(student);

        return "redirect:/student";
    }

    // ================== UPDATE ==================

    @RequestMapping("/student/update/{rollNo}")
    public String updateStudentForm(@PathVariable("rollNo") int rollNo,
                                    Model model) {

        Student std = null;

        for (Student student : studentList) {

            if (student.getRollNo() == rollNo) {
                std = student;
                break;
            }
        }

        model.addAttribute("student", std);

        return "update-student";
    }

    @RequestMapping(value = "/student/modify", method = RequestMethod.POST)
    public String updateStudent(@ModelAttribute("student") Student student) {

        for (Student std : studentList) {

            if (std.getRollNo() == student.getRollNo()) {

                std.setName(student.getName());
                std.setCourse(student.getCourse());
                std.setBranch(student.getBranch());
                std.setAddress(student.getAddress());
                std.setMobile(student.getMobile());
                std.setFees(student.getFees());

                break;
            }
        }

        return "redirect:/student";
    }

    // ================== INFO ==================

    @RequestMapping("/student/info/{rollNo}")
    public String studentInfo(@PathVariable("rollNo") int rollNo,
                              Model model) {

        Student std = null;

        for (Student student : studentList) {

            if (student.getRollNo() == rollNo) {
                std = student;
                break;
            }
        }

        model.addAttribute("student", std);

        return "student-info";
    }

    // ================== DELETE ==================

    @RequestMapping("/student/delete/{rollNo}")
    public String deleteStudent(@PathVariable("rollNo") int rollNo) {

        Student std = null;

        for (Student student : studentList) {

            if (student.getRollNo() == rollNo) {
                std = student;
                break;
            }
        }

        if (std != null) {
            studentList.remove(std);
        }

        return "redirect:/student";
    }

}